package com.lucasnowicki.springbootpracticeone;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@SpringBootApplication
@Log
public class SpringbootpracticeoneApplication implements CommandLineRunner {

    private final DataSource dataSource;

    public SpringbootpracticeoneApplication(DataSource dataSource) {
        this.dataSource = dataSource;
    }

	public static void main(String[] args) {
		SpringApplication.run(SpringbootpracticeoneApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        log.info("Database connection established with  " + dataSource.toString());
        final JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        jdbcTemplate.execute("select 1");
    }
}
