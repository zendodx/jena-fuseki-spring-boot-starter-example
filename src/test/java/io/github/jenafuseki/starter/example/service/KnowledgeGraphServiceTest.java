package io.github.jenafuseki.starter.example.service;

import io.github.jenafuseki.starter.config.JenaFusekiProperties;
import io.github.jenafuseki.starter.core.wrapper.SelectWrapper;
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
                PREFIX travel: <http://travel.evalkit.com/> 
                PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#> 
                PREFIX xsd: <http://www.w3.org/2001/XMLSchema#> 
                SELECT ?hotelName ?cityName ?starLevel ?rating 
                WHERE { ?city rdfs:label ?cityName . ?hotel travel:locatedIn ?city ; travel:hotelName ?hotelName ; travel:starLevel ?starLevel ; travel:rating ?rating }
                """;
        Map<String, RDFNode> stringRDFNodeMap = knowledgeGraphService.selectOne(sparql);
        System.out.println(stringRDFNodeMap);
    }

    @Test
    public void testSelectOne2() {
        SelectWrapper wrapper = new SelectWrapper()
                .prefix("travel", "http://travel.evalkit.com/")
                .prefixRdfs()
                .prefixXsd()
                .select("?hotelName", "?cityName", "?starLevel", "?rating")
                .triple("?city", "rdfs:label", "?cityName")
                .triple("?hotel", "travel:locatedIn", "?city")
                .triple("?hotel", "travel:hotelName", "?hotelName")
                .triple("?hotel", "travel:starLevel", "?starLevel")
                .triple("?hotel", "travel:rating", "?rating");
        Map<String, RDFNode> stringRDFNodeMap = knowledgeGraphService.selectOne(wrapper);
        System.out.println(stringRDFNodeMap);
    }

    @Test
    public void testSelectOne3() {
        SelectWrapper wrapper = new SelectWrapper()
                .prefix("travel", "http://travel.evalkit.com/")
                .prefixRdfs()
                .prefixXsd()
                .select("?hotelName", "?cityName", "?starLevel", "?rating")
                .triple("?city", "rdfs:label", "?cityName")
                .triple("?hotel", "travel:locatedIn", "?city")
                .triple("?hotel", "travel:hotelName", "?hotelName")
                .triple("?hotel", "travel:starLevel", "?starLevel")
                .triple("?hotel", "travel:rating", "?rating")
                .filterEq("?starLevel", "\"5\"^^xsd:integer")
                .filterGt("?rating", "\"4.5\"^^xsd:decimal")
                .orderByDesc("?rating")
                .limit(20);
        Map<String, RDFNode> stringRDFNodeMap = knowledgeGraphService.selectOne(wrapper);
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

