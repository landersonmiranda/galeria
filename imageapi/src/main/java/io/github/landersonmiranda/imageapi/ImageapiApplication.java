package io.github.landersonmiranda.imageapi;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ImageapiApplication {

 /*
	@Bean
	public CommandLineRunner commandLineRunner(@Autowired ImageRepository repository){
		return args -> {
			Image image = Image.builder()
					.extension(ImageExtension.GIF)
					.name("imageLanderson")
					.tags("test")
					.size(1000L)
					.build();

			repository.save(image);
		};
	}
	*/

	public static void main(String[] args) {
		SpringApplication.run(ImageapiApplication.class, args);
	}

}
