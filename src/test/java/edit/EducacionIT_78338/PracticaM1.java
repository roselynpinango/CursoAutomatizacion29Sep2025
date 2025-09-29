package edit.EducacionIT_78338;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticaM1 {
	// Comentario de una linea
	
	/*
	 * Comentario de 
	 * más de una línea
	 */
	
	@Test
	public void buscarProductoEnEdge() {
		// Automatización del caso de prueba positivo "Buscar Productos"
		// (1) Definir en qué navegador vamos a hacer la prueba
		WebDriver navegador = new EdgeDriver();
		
		// (2) Podrías maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		// (3) Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// (4) Escribir el producto que queremos buscar (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress"); 
		
		// (5) Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// (6) Cerrar el navegador
		//navegador.close();
	}	
	
	@Test
	public void buscarProductoEnFirefox() {
		// Automatización del caso de prueba positivo "Buscar Productos"
		// (1) Definir en qué navegador vamos a hacer la prueba
		WebDriver navegador = new FirefoxDriver();
		
		// (2) Podrías maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		/*
		navegador.getCurrentUrl(); // Devuelve la URL
		navegador.getTitle(); // Devuelve el título de página
		*/
		
		// (3) Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// (4) Escribir el producto que queremos buscar (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress"); 
		
		// (5) Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// (6) Cerrar el navegador
		//navegador.close();
	}	
	
	@Test
	public void buscarProductoEnChrome() {
		// Automatización del caso de prueba positivo "Buscar Productos"
		// (1) Definir en qué navegador vamos a hacer la prueba
		WebDriverManager.chromedriver().setup();
		
		WebDriver navegador = new ChromeDriver();
		
		// (2) Podrías maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		// (3) Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// (4) Escribir el producto que queremos buscar (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress"); 
		
		// (5) Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// (6) Cerrar el navegador
		navegador.close();
	}
	
	@Test
	public void buscarProductoEnBrave() {
		// Automatización del caso de prueba positivo "Buscar Productos"
		// (1) Definir en qué navegador vamos a hacer la prueba
		//System.setProperty("webdriver.chrome.driver", "ruta/al/chromedriver.exe");
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		
		WebDriver navegador = new ChromeDriver(options);
		navegador.get("http://www.automationpractice.pl");

		// (2) Podrías maximizar la ventana y limpiar las cookies
		navegador.manage().window().maximize();
		navegador.manage().deleteAllCookies();
		
		// (3) Acceder a la URL
		navegador.get("http://www.automationpractice.pl");
		
		// (4) Escribir el producto que queremos buscar (Campo de Texto)
		WebElement txtBuscador = navegador.findElement(By.id("search_query_top"));
		txtBuscador.sendKeys("dress"); 
		
		// (5) Simulamos que presionamos la tecla Enter
		txtBuscador.sendKeys(Keys.ENTER);
		
		// (6) Cerrar el navegador
		//navegador.close();
	}
}
