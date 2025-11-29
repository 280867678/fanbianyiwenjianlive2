package org.jsoup.select;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter.FilterResult;

public class Collector {

    private static class Accumulator implements NodeVisitor {
        private final Elements elements;
        private final Evaluator eval;
        private final Element root;

        public void tail(Node node, int i) {
        }

        Accumulator(Element element, Elements elements, Evaluator evaluator) {
            this.root = element;
            this.elements = elements;
            this.eval = evaluator;
        }

        public void head(Node node, int i) {
            if ((node instanceof Element) != 0) {
                Element element = (Element) node;
                if (this.eval.matches(this.root, element) != 0) {
                    this.elements.add(element);
                }
            }
        }
    }

    private static class FirstFinder implements NodeFilter {
        private final Evaluator eval;
        private Element match = null;
        private final Element root;

        FirstFinder(Element element, Evaluator evaluator) {
            this.root = element;
            this.eval = evaluator;
        }

        public FilterResult head(Node node, int i) {
            if ((node instanceof Element) != 0) {
                Element element = (Element) node;
                if (this.eval.matches(this.root, element) != 0) {
                    this.match = element;
                    return FilterResult.STOP;
                }
            }
            return FilterResult.CONTINUE;
        }

        public FilterResult tail(Node node, int i) {
            return FilterResult.CONTINUE;
        }
    }

    private Collector() {
    }

    public static Elements collect(Evaluator evaluator, Element element) {
        Elements elements = new Elements();
        NodeTraversor.traverse(new Accumulator(element, elements, evaluator), (Node) element);
        return elements;
    }

    public static Element findFirst(Evaluator evaluator, Element element) {
        NodeFilter firstFinder = new FirstFinder(element, evaluator);
        NodeTraversor.filter(firstFinder, (Node) element);
        return firstFinder.match;
    }
}
