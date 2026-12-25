package jp.vemi.jsoncmapper.regression;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Node;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FatJarPublicationTest {
    @Test
    void publishesMainJarAndAllSourcesAndJavadocClassifiers() {
        assertEquals(".jar,all.jar,javadoc.jar,sources.jar", System.getProperty("fatJarPublicationArtifacts"));
    }

    @Test
    void pomUsesJarPackaging() throws Exception {
        File pom = new File(System.getProperty("fatJarPublicationPom"));
        Node packaging = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(pom).getElementsByTagName("packaging").item(0);
        assertEquals("jar", packaging == null ? null : packaging.getTextContent());
    }
}
