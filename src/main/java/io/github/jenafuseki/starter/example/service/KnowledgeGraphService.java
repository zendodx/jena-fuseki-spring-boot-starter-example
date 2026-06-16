package io.github.jenafuseki.starter.example.service;

import io.github.jenafuseki.starter.core.JenaFusekiTemplate;
import io.github.jenafuseki.starter.core.wrapper.SelectWrapper;
import org.apache.jena.rdf.model.RDFNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class KnowledgeGraphService {

    @Autowired
    private JenaFusekiTemplate fusekiTemplate;

    /**
     * 查询单条结果
     */
    public Map<String, RDFNode> selectOne(String sparql) {
        return fusekiTemplate.selectOne(sparql);
    }

    public Map<String, RDFNode> selectOne(SelectWrapper wrapper) {
        return fusekiTemplate.selectOne(wrapper);
    }

    /**
     * 查询所有结果
     */
    public List<Map<String, RDFNode>> select(String sparql) {
        return fusekiTemplate.select(sparql);
    }
}
