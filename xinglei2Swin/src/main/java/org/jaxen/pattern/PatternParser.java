package org.jaxen.pattern;

import java.util.List;
import java.util.ListIterator;
import org.jaxen.JaxenException;
import org.jaxen.JaxenHandler;
import org.jaxen.expr.DefaultAllNodeStep;
import org.jaxen.expr.DefaultCommentNodeStep;
import org.jaxen.expr.DefaultFilterExpr;
import org.jaxen.expr.DefaultNameStep;
import org.jaxen.expr.DefaultProcessingInstructionNodeStep;
import org.jaxen.expr.DefaultStep;
import org.jaxen.expr.DefaultTextNodeStep;
import org.jaxen.expr.DefaultXPathFactory;
import org.jaxen.expr.Expr;
import org.jaxen.expr.FilterExpr;
import org.jaxen.expr.LocationPath;
import org.jaxen.expr.Predicate;
import org.jaxen.expr.PredicateSet;
import org.jaxen.expr.Step;
import org.jaxen.expr.UnionExpr;
import org.jaxen.saxpath.SAXPathException;
import org.jaxen.saxpath.helpers.XPathReaderFactory;

public class PatternParser {
    private static final boolean TRACE = false;
    private static final boolean USE_HANDLER = false;
    static /* synthetic */ Class class$org$jaxen$expr$DefaultStep;

    public static Pattern parse(String str) throws JaxenException, SAXPathException {
        Object createReader = XPathReaderFactory.createReader();
        Object jaxenHandler = new JaxenHandler();
        jaxenHandler.setXPathFactory(new DefaultXPathFactory());
        createReader.setXPathHandler(jaxenHandler);
        createReader.parse(str);
        return convertExpr(jaxenHandler.getXPathExpr().getRootExpr()).simplify();
    }

    protected static Pattern convertExpr(Expr expr) throws JaxenException {
        if (expr instanceof LocationPath) {
            return convertExpr((LocationPath) expr);
        }
        Pattern locationPathPattern;
        if (expr instanceof FilterExpr) {
            locationPathPattern = new LocationPathPattern();
            locationPathPattern.addFilter((FilterExpr) expr);
            return locationPathPattern;
        } else if (expr instanceof UnionExpr) {
            UnionExpr unionExpr = (UnionExpr) expr;
            return new UnionPattern(convertExpr(unionExpr.getLHS()), convertExpr(unionExpr.getRHS()));
        } else {
            locationPathPattern = new LocationPathPattern();
            locationPathPattern.addFilter(new DefaultFilterExpr(expr, new PredicateSet()));
            return locationPathPattern;
        }
    }

    protected static LocationPathPattern convertExpr(LocationPath locationPath) throws JaxenException {
        LocationPathPattern locationPathPattern = new LocationPathPattern();
        List steps = locationPath.getSteps();
        ListIterator listIterator = steps.listIterator(steps.size());
        Object obj = 1;
        LocationPathPattern locationPathPattern2 = locationPathPattern;
        while (listIterator.hasPrevious()) {
            Step step = (Step) listIterator.previous();
            if (obj != null) {
                obj = null;
                locationPathPattern2 = convertStep(locationPathPattern2, step);
            } else {
                if (navigationStep(step)) {
                    Pattern locationPathPattern3 = new LocationPathPattern();
                    int axis = step.getAxis();
                    if (axis != 2) {
                        if (axis != 12) {
                            locationPathPattern2.setParentPattern(locationPathPattern3);
                            locationPathPattern2 = locationPathPattern3;
                        }
                    }
                    locationPathPattern2.setAncestorPattern(locationPathPattern3);
                    locationPathPattern2 = locationPathPattern3;
                }
                locationPathPattern2 = convertStep(locationPathPattern2, step);
            }
        }
        if (locationPath.isAbsolute() != null) {
            locationPathPattern2.setParentPattern(new LocationPathPattern(NodeTypeTest.DOCUMENT_TEST));
        }
        return locationPathPattern;
    }

    protected static LocationPathPattern convertStep(LocationPathPattern locationPathPattern, Step step) throws JaxenException {
        if (!(step instanceof DefaultAllNodeStep)) {
            boolean z = step instanceof DefaultCommentNodeStep;
            if (z) {
                locationPathPattern.setNodeTest(NodeTypeTest.COMMENT_TEST);
            } else if (step instanceof DefaultProcessingInstructionNodeStep) {
                locationPathPattern.setNodeTest(NodeTypeTest.PROCESSING_INSTRUCTION_TEST);
            } else if (step instanceof DefaultTextNodeStep) {
                locationPathPattern.setNodeTest(TextNodeTest.SINGLETON);
            } else if (z) {
                locationPathPattern.setNodeTest(NodeTypeTest.COMMENT_TEST);
            } else if (step instanceof DefaultNameStep) {
                DefaultNameStep defaultNameStep = (DefaultNameStep) step;
                String localName = defaultNameStep.getLocalName();
                String prefix = defaultNameStep.getPrefix();
                int axis = defaultNameStep.getAxis();
                short s = (short) 1;
                if (axis == 9) {
                    s = (short) 2;
                }
                if (defaultNameStep.isMatchesAnyName()) {
                    if (prefix.length() != 0) {
                        if (!prefix.equals("*")) {
                            locationPathPattern.setNodeTest(new NamespaceTest(prefix, s));
                        }
                    }
                    if (axis == 9) {
                        locationPathPattern.setNodeTest(NodeTypeTest.ATTRIBUTE_TEST);
                    } else {
                        locationPathPattern.setNodeTest(NodeTypeTest.ELEMENT_TEST);
                    }
                } else {
                    locationPathPattern.setNodeTest(new NameTest(localName, s));
                }
                return convertDefaultStep(locationPathPattern, defaultNameStep);
            } else if (step instanceof DefaultStep) {
                return convertDefaultStep(locationPathPattern, (DefaultStep) step);
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Cannot convert: ");
                stringBuffer.append(step);
                stringBuffer.append(" to a Pattern");
                throw new JaxenException(stringBuffer.toString());
            }
        } else if (step.getAxis() == 9) {
            locationPathPattern.setNodeTest(NodeTypeTest.ATTRIBUTE_TEST);
        } else {
            locationPathPattern.setNodeTest(NodeTypeTest.ELEMENT_TEST);
        }
        return locationPathPattern;
    }

    protected static LocationPathPattern convertDefaultStep(LocationPathPattern locationPathPattern, DefaultStep defaultStep) throws JaxenException {
        DefaultStep<Predicate> predicates = defaultStep.getPredicates();
        if (!predicates.isEmpty()) {
            Object defaultFilterExpr = new DefaultFilterExpr(new PredicateSet());
            for (Predicate addPredicate : predicates) {
                defaultFilterExpr.addPredicate(addPredicate);
            }
            locationPathPattern.addFilter(defaultFilterExpr);
        }
        return locationPathPattern;
    }

    protected static boolean navigationStep(Step step) {
        if (step instanceof DefaultNameStep) {
            return true;
        }
        Class cls = step.getClass();
        Object obj = class$org$jaxen$expr$DefaultStep;
        if (obj == null) {
            obj = class$("org.jaxen.expr.DefaultStep");
            class$org$jaxen$expr$DefaultStep = obj;
        }
        if (cls.equals(obj)) {
            return step.getPredicates().isEmpty() ^ 1;
        }
        return true;
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            throw new NoClassDefFoundError(str2.getMessage());
        }
    }
}
