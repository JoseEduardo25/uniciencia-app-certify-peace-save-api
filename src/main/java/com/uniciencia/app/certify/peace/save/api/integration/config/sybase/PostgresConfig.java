package com.uniciencia.app.certify.peace.save.api.integration.config.sybase;

import java.util.Properties;

import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.uniciencia.app.certify.peace.save.api.integration.service.jpa.repository",
        entityManagerFactoryRef = "postgresEntityManagerFactory",
        transactionManagerRef = "postgresTransactionManager"
)
public class PostgresConfig {

    private static final Logger log = LoggerFactory.getLogger(PostgresConfig.class);

    @Value("${app.datasource.postgres.host}")
    private String host;

    @Value("${app.datasource.postgres.port}")
    private int port;

    @Value("${app.datasource.postgres.db}")
    private String db;

    @Value("${app.datasource.postgres.username}")
    private String username;

    @Value("${app.datasource.postgres.password}")
    private String password;

    @Bean(name = "postgresDataSource")
    public DataSource postgresDataSource() {

        log.info("🔌 Iniciando DataSource PostgreSQL");
        log.info("➡ Host: {}", host);
        log.info("➡ Port: {}", port);
        log.info("➡ DB: {}", db);
        log.info("➡ User: {}", username);

        String jdbcUrl = String.format(
                "jdbc:postgresql://%s:%d/%s",
                host, port, db
        );

        log.info("➡ JDBC URL: {}", jdbcUrl);

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("org.postgresql.Driver");

        config.setPoolName("PostgresHikari");
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(1);
        config.setConnectionTimeout(30000);
        config.setMaxLifetime(600000);

        log.info("DataSource PostgreSQL configurado");

        return new HikariDataSource(config);
    }

    @Bean(name = "postgresEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean postgresEntityManagerFactory(
            @Qualifier("postgresDataSource") DataSource dataSource) {

        log.info("🧠 Creando EntityManagerFactory PostgreSQL");

        LocalContainerEntityManagerFactoryBean emf =
                new LocalContainerEntityManagerFactoryBean();

        emf.setDataSource(dataSource);
        emf.setPackagesToScan(
                "com.uniciencia.app.certify.peace.save.api.integration.service.jpa.entity"
        );

        emf.setPersistenceProviderClass(HibernatePersistenceProvider.class);

        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        props.put("hibernate.hbm2ddl.auto", "none");

        emf.setJpaProperties(props);

        log.info("EntityManagerFactory PostgreSQL creado");

        return emf;
    }

    @Bean(name = "postgresTransactionManager")
    public PlatformTransactionManager postgresTransactionManager(
            @Qualifier("postgresEntityManagerFactory") EntityManagerFactory emf) {

        log.info("Creando TransactionManager PostgreSQL");

        return new JpaTransactionManager(emf);
    }
}
