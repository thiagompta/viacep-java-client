import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Principal {

    public static void main(String[] args) throws Exception {

        Scanner leitura = new Scanner(System.in);
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        List<Endereco> enderecos = new ArrayList<>();
        String busca = "";
        while (!busca.equalsIgnoreCase("sair")) {
            System.out.println("Digite um CEP ou 'sair' para encerrar:");
            String cep = leitura.nextLine();
            if (cep.equalsIgnoreCase("sair")) {
                break;
            }
            String enderecoApi = "https://viacep.com.br/ws/" + cep + "/json/";
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(enderecoApi))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            Endereco endereco = gson.fromJson(response.body(), Endereco.class);
            enderecos.add(endereco);
            System.out.println("\nEndereço encontrado:");
            System.out.println(endereco);
        }

        FileWriter escrita = new FileWriter("ceps.json");
        escrita.write(gson.toJson(enderecos));
        escrita.close();
    }
}