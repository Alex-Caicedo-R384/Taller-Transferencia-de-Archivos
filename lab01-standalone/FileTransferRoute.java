import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class FileTransferRoute extends RouteBuilder {
  public static void main(String[] args) throws Exception {
    Main main = new Main();
    main.configure().addRoutesBuilder(new FileTransferRoute());
    main.run();
  }

  @Override
  public void configure() throws Exception {

    from("file:C:/Users/Alex/Documents/Proyectos_Visual_Code/camel-labs/lab01-standalone/input"
        + "?include=.*\\.csv"
        + "&noop=true")                                 
      .log("[${date:now:yyyy-MM-dd HH:mm:ss}] Iniciando proceso para: ${header.CamelFileName}")
      .log("Procesando archivo: ${file:name}")
      .convertBodyTo(String.class)                        
      .transform().simple("${body.toUpperCase()}")        
      .to("file:C:/Users/Alex/Documents/Proyectos_Visual_Code/camel-labs/lab01-standalone/output")
      .setBody(simple("[${date:now:yyyy-MM-dd HH:mm:ss}] Procesado ${header.CamelFileName}\n"))
      .to("file:C:/Users/Alex/Documents/Proyectos_Visual_Code/camel-labs/lab01-standalone/logs?fileName=camel.log&fileExist=Append");
  }
}
