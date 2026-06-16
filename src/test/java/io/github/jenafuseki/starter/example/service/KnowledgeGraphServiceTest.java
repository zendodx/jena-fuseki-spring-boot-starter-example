package io.github.jenafuseki.starter.example.service;

import io.github.jenafuseki.starter.config.JenaFusekiProperties;
import org.apache.jena.rdf.model.RDFNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
class KnowledgeGraphServiceTest {

    @Autowired
    KnowledgeGraphService knowledgeGraphService;

    @Autowired
    JenaFusekiProperties fusekiProperties;

    @Test
    public void testSelectOne() {
        System.out.println("=== Fuseki 配置 ===");
        System.out.println("serverUrl : " + fusekiProperties.getServerUrl());
        System.out.println("dataset   : " + fusekiProperties.getDataset());
        System.out.println("queryEndpoint: " + fusekiProperties.buildQueryEndpoint());

        String sparql = """
                PREFIX travel: <http://travel.evalkit.com/>\s
                PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>\s
                PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>\s
                SELECT ?hotelName ?cityName ?starLevel ?rating WHERE { ?city rdfs:label ?cityName . ?hotel travel:locatedIn ?city ; travel:hotelName ?hotelName ; travel:starLevel ?starLevel ; travel:rating ?rating }
                """;
        Map<String, RDFNode> stringRDFNodeMap = knowledgeGraphService.selectOne(sparql);
        System.out.println(stringRDFNodeMap);
    }

    @Test
    public void testSelect() {
        String sparql = """
                PREFIX travel: <http://travel.evalkit.com/>\s
                PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>\s
                PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>\s
                SELECT ?hotelName ?cityName ?starLevel ?rating WHERE { ?city rdfs:label ?cityName . ?hotel travel:locatedIn ?city ; travel:hotelName ?hotelName ; travel:starLevel ?starLevel ; travel:rating ?rating }
                """;
        List<Map<String, RDFNode>> maps = knowledgeGraphService.select(sparql);
        System.out.println(maps);
    }
}

