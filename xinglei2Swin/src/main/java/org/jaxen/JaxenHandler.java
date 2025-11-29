package org.jaxen;

import java.util.Iterator;
import java.util.LinkedList;
import org.jaxen.expr.DefaultXPathFactory;
import org.jaxen.expr.Expr;
import org.jaxen.expr.FilterExpr;
import org.jaxen.expr.FunctionCallExpr;
import org.jaxen.expr.LocationPath;
import org.jaxen.expr.Predicate;
import org.jaxen.expr.Predicated;
import org.jaxen.expr.Step;
import org.jaxen.expr.XPathExpr;
import org.jaxen.expr.XPathFactory;
import org.jaxen.saxpath.XPathHandler;

public class JaxenHandler implements XPathHandler {
    protected boolean simplified;
    protected LinkedList stack = new LinkedList();
    private XPathExpr xpath;
    private XPathFactory xpathFactory = new DefaultXPathFactory();

    public void startAdditiveExpr() {
    }

    public void startAndExpr() {
    }

    public void startEqualityExpr() {
    }

    public void startMultiplicativeExpr() {
    }

    public void startOrExpr() {
    }

    public void startRelationalExpr() {
    }

    public void startUnaryExpr() {
    }

    public void startUnionExpr() {
    }

    public void setXPathFactory(XPathFactory xPathFactory) {
        this.xpathFactory = xPathFactory;
    }

    public XPathFactory getXPathFactory() {
        return this.xpathFactory;
    }

    public XPathExpr getXPathExpr() {
        return getXPathExpr(true);
    }

    public XPathExpr getXPathExpr(boolean z) {
        if (z && !this.simplified) {
            this.xpath.simplify();
            this.simplified = true;
        }
        return this.xpath;
    }

    public void startXPath() {
        this.simplified = false;
        pushFrame();
    }

    public void endXPath() throws JaxenException {
        this.xpath = getXPathFactory().createXPath((Expr) pop());
        popFrame();
    }

    public void startPathExpr() {
        pushFrame();
    }

    public void endPathExpr() throws JaxenException {
        FilterExpr filterExpr;
        LocationPath locationPath = null;
        if (stackSize() == 2) {
            locationPath = (LocationPath) pop();
            filterExpr = (FilterExpr) pop();
        } else {
            Object pop = pop();
            if (pop instanceof LocationPath) {
                locationPath = (LocationPath) pop;
                filterExpr = null;
            } else {
                filterExpr = (FilterExpr) pop;
            }
        }
        popFrame();
        push(getXPathFactory().createPathExpr(filterExpr, locationPath));
    }

    public void startAbsoluteLocationPath() throws JaxenException {
        pushFrame();
        push(getXPathFactory().createAbsoluteLocationPath());
    }

    public void endAbsoluteLocationPath() throws JaxenException {
        endLocationPath();
    }

    public void startRelativeLocationPath() throws JaxenException {
        pushFrame();
        push(getXPathFactory().createRelativeLocationPath());
    }

    public void endRelativeLocationPath() throws JaxenException {
        endLocationPath();
    }

    protected void endLocationPath() throws JaxenException {
        LocationPath locationPath = (LocationPath) peekFrame().removeFirst();
        addSteps(locationPath, popFrame().iterator());
        push(locationPath);
    }

    protected void addSteps(LocationPath locationPath, Iterator it) {
        while (it.hasNext()) {
            locationPath.addStep((Step) it.next());
        }
    }

    public void startNameStep(int i, String str, String str2) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createNameStep(i, str, str2));
    }

    public void endNameStep() {
        endStep();
    }

    public void startTextNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createTextNodeStep(i));
    }

    public void endTextNodeStep() {
        endStep();
    }

    public void startCommentNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createCommentNodeStep(i));
    }

    public void endCommentNodeStep() {
        endStep();
    }

    public void startAllNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createAllNodeStep(i));
    }

    public void endAllNodeStep() {
        endStep();
    }

    public void startProcessingInstructionNodeStep(int i, String str) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createProcessingInstructionNodeStep(i, str));
    }

    public void endProcessingInstructionNodeStep() {
        endStep();
    }

    protected void endStep() {
        Step step = (Step) peekFrame().removeFirst();
        addPredicates(step, popFrame().iterator());
        push(step);
    }

    public void startPredicate() {
        pushFrame();
    }

    public void endPredicate() throws JaxenException {
        Predicate createPredicate = getXPathFactory().createPredicate((Expr) pop());
        popFrame();
        push(createPredicate);
    }

    public void startFilterExpr() {
        pushFrame();
    }

    public void endFilterExpr() throws JaxenException {
        Predicated createFilterExpr = getXPathFactory().createFilterExpr((Expr) peekFrame().removeFirst());
        addPredicates(createFilterExpr, popFrame().iterator());
        push(createFilterExpr);
    }

    protected void addPredicates(Predicated predicated, Iterator it) {
        while (it.hasNext()) {
            predicated.addPredicate((Predicate) it.next());
        }
    }

    protected void returnExpr() {
        Expr expr = (Expr) pop();
        popFrame();
        push(expr);
    }

    public void endOrExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createOrExpr(expr, (Expr) pop()));
        }
    }

    public void endAndExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createAndExpr(expr, (Expr) pop()));
        }
    }

    public void endEqualityExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createEqualityExpr(expr, (Expr) pop(), i));
        }
    }

    public void endRelationalExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createRelationalExpr(expr, (Expr) pop(), i));
        }
    }

    public void endAdditiveExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createAdditiveExpr(expr, (Expr) pop(), i));
        }
    }

    public void endMultiplicativeExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createMultiplicativeExpr(expr, (Expr) pop(), i));
        }
    }

    public void endUnaryExpr(int i) throws JaxenException {
        if (i != 0) {
            push(getXPathFactory().createUnaryExpr((Expr) pop(), i));
        }
    }

    public void endUnionExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createUnionExpr(expr, (Expr) pop()));
        }
    }

    public void number(int i) throws JaxenException {
        push(getXPathFactory().createNumberExpr(i));
    }

    public void number(double d) throws JaxenException {
        push(getXPathFactory().createNumberExpr(d));
    }

    public void literal(String str) throws JaxenException {
        push(getXPathFactory().createLiteralExpr(str));
    }

    public void variableReference(String str, String str2) throws JaxenException {
        push(getXPathFactory().createVariableReferenceExpr(str, str2));
    }

    public void startFunction(String str, String str2) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createFunctionCallExpr(str, str2));
    }

    public void endFunction() {
        FunctionCallExpr functionCallExpr = (FunctionCallExpr) peekFrame().removeFirst();
        addParameters(functionCallExpr, popFrame().iterator());
        push(functionCallExpr);
    }

    protected void addParameters(FunctionCallExpr functionCallExpr, Iterator it) {
        while (it.hasNext()) {
            functionCallExpr.addParameter((Expr) it.next());
        }
    }

    protected int stackSize() {
        return peekFrame().size();
    }

    protected void push(Object obj) {
        peekFrame().addLast(obj);
    }

    protected Object pop() {
        return peekFrame().removeLast();
    }

    protected boolean canPop() {
        return peekFrame().size() > 0;
    }

    protected void pushFrame() {
        this.stack.addLast(new LinkedList());
    }

    protected LinkedList popFrame() {
        return (LinkedList) this.stack.removeLast();
    }

    protected LinkedList peekFrame() {
        return (LinkedList) this.stack.getLast();
    }
}
