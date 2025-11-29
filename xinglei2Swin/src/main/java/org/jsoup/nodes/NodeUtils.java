package org.jsoup.nodes;

import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.parser.HtmlTreeBuilder;
import org.jsoup.parser.Parser;

final class NodeUtils {
    NodeUtils() {
    }

    static OutputSettings outputSettings(Node node) {
        node = node.ownerDocument();
        if (node == null) {
            node = new Document("");
        }
        return node.outputSettings();
    }

    static Parser parser(Node node) {
        node = node.ownerDocument();
        return (node == null || node.parser() == null) ? new Parser(new HtmlTreeBuilder()) : node.parser();
    }
}
