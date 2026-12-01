package br.com.rafael.livro.serviceAPI;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConvertDados implements IConvertDados{

    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        JsonNode raiz = mapper.readTree(json);
        JsonNode items = raiz.get("items");

        Map<String, Object> dados = new HashMap<>();
        dados.put("livros", items);

        return mapper.convertValue(dados, classe);
    }

    @Override
    public <T> List<T> obterListaDados(String json, Class<T> classe) {

        JsonNode raiz = mapper.readTree(json);

        JsonNode items = raiz.get("items");

        return mapper.convertValue(
                items,
                mapper.getTypeFactory()
                        .constructCollectionType(List.class, classe)
        );
    }
}
