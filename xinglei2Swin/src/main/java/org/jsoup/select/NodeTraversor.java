package org.jsoup.select;

import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter.FilterResult;

public class NodeTraversor {
    public static void traverse(NodeVisitor nodeVisitor, Node node) {
        Node node2 = node;
        int i = 0;
        while (node2 != null) {
            nodeVisitor.head(node2, i);
            if (node2.childNodeSize() > 0) {
                node2 = node2.childNode(0);
                i++;
            } else {
                while (node2.nextSibling() == null && i > 0) {
                    nodeVisitor.tail(node2, i);
                    node2 = node2.parentNode();
                    i--;
                }
                nodeVisitor.tail(node2, i);
                if (node2 != node) {
                    node2 = node2.nextSibling();
                } else {
                    return;
                }
            }
        }
    }

    public static void traverse(NodeVisitor nodeVisitor, Elements elements) {
        Validate.notNull(nodeVisitor);
        Validate.notNull(elements);
        elements = elements.iterator();
        while (elements.hasNext()) {
            traverse(nodeVisitor, (Element) elements.next());
        }
    }

    public static FilterResult filter(NodeFilter nodeFilter, Node node) {
        Node node2 = node;
        int i = 0;
        while (node2 != null) {
            FilterResult head = nodeFilter.head(node2, i);
            if (head == FilterResult.STOP) {
                return head;
            }
            if (head != FilterResult.CONTINUE || node2.childNodeSize() <= 0) {
                Node parentNode;
                while (node2.nextSibling() == null && i > 0) {
                    if (head == FilterResult.CONTINUE || head == FilterResult.SKIP_CHILDREN) {
                        head = nodeFilter.tail(node2, i);
                        if (head == FilterResult.STOP) {
                            return head;
                        }
                    }
                    parentNode = node2.parentNode();
                    i--;
                    if (head == FilterResult.REMOVE) {
                        node2.remove();
                    }
                    head = FilterResult.CONTINUE;
                    node2 = parentNode;
                }
                if (head == FilterResult.CONTINUE || head == FilterResult.SKIP_CHILDREN) {
                    head = nodeFilter.tail(node2, i);
                    if (head == FilterResult.STOP) {
                        return head;
                    }
                }
                if (node2 == node) {
                    return head;
                }
                parentNode = node2.nextSibling();
                if (head == FilterResult.REMOVE) {
                    node2.remove();
                }
                node2 = parentNode;
            } else {
                node2 = node2.childNode(0);
                i++;
            }
        }
        return FilterResult.CONTINUE;
    }

    public static void filter(NodeFilter nodeFilter, Elements elements) {
        Validate.notNull(nodeFilter);
        Validate.notNull(elements);
        elements = elements.iterator();
        while (elements.hasNext()) {
            if (filter(nodeFilter, (Element) elements.next()) == FilterResult.STOP) {
                return;
            }
        }
    }
}
