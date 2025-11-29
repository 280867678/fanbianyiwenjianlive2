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

/* loaded from: classes11.dex */
public class JaxenHandler implements XPathHandler {
    protected boolean simplified;
    private XPathExpr xpath;
    protected LinkedList stack = new LinkedList();
    private XPathFactory xpathFactory = new DefaultXPathFactory();

    @Override // org.jaxen.saxpath.XPathHandler
    public void startAdditiveExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startAndExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startEqualityExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startMultiplicativeExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startOrExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startRelationalExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startUnaryExpr() {
    }

    @Override // org.jaxen.saxpath.XPathHandler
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

    @Override // org.jaxen.saxpath.XPathHandler
    public void startXPath() {
        this.simplified = false;
        pushFrame();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endXPath() throws JaxenException {
        this.xpath = getXPathFactory().createXPath((Expr) pop());
        popFrame();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startPathExpr() {
        pushFrame();
    }

    @Override // org.jaxen.saxpath.XPathHandler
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

    @Override // org.jaxen.saxpath.XPathHandler
    public void startAbsoluteLocationPath() throws JaxenException {
        pushFrame();
        push(getXPathFactory().createAbsoluteLocationPath());
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endAbsoluteLocationPath() throws JaxenException {
        endLocationPath();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startRelativeLocationPath() throws JaxenException {
        pushFrame();
        push(getXPathFactory().createRelativeLocationPath());
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endRelativeLocationPath() throws JaxenException {
        endLocationPath();
    }

    protected void endLocationPath() throws JaxenException {
        LocationPath locationPath = (LocationPath) peekFrame().removeFirst();
        addSteps(locationPath, popFrame().iterator());
        push(locationPath);
    }

    protected void addSteps(LocationPath locationPath, Iterator it2) {
        while (it2.hasNext()) {
            locationPath.addStep((Step) it2.next());
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startNameStep(int i, String str, String str2) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createNameStep(i, str, str2));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endNameStep() {
        endStep();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startTextNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createTextNodeStep(i));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endTextNodeStep() {
        endStep();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startCommentNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createCommentNodeStep(i));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endCommentNodeStep() {
        endStep();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startAllNodeStep(int i) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createAllNodeStep(i));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endAllNodeStep() {
        endStep();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startProcessingInstructionNodeStep(int i, String str) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createProcessingInstructionNodeStep(i, str));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endProcessingInstructionNodeStep() {
        endStep();
    }

    protected void endStep() {
        Predicated predicated = (Step) peekFrame().removeFirst();
        addPredicates(predicated, popFrame().iterator());
        push(predicated);
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startPredicate() {
        pushFrame();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endPredicate() throws JaxenException {
        Predicate createPredicate = getXPathFactory().createPredicate((Expr) pop());
        popFrame();
        push(createPredicate);
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startFilterExpr() {
        pushFrame();
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endFilterExpr() throws JaxenException {
        FilterExpr createFilterExpr = getXPathFactory().createFilterExpr((Expr) peekFrame().removeFirst());
        addPredicates(createFilterExpr, popFrame().iterator());
        push(createFilterExpr);
    }

    protected void addPredicates(Predicated predicated, Iterator it2) {
        while (it2.hasNext()) {
            predicated.addPredicate((Predicate) it2.next());
        }
    }

    protected void returnExpr() {
        popFrame();
        push((Expr) pop());
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endOrExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createOrExpr(expr, (Expr) pop()));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endAndExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createAndExpr(expr, (Expr) pop()));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endEqualityExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createEqualityExpr(expr, (Expr) pop(), i));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endRelationalExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createRelationalExpr(expr, (Expr) pop(), i));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endAdditiveExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createAdditiveExpr(expr, (Expr) pop(), i));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endMultiplicativeExpr(int i) throws JaxenException {
        if (i != 0) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createMultiplicativeExpr(expr, (Expr) pop(), i));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endUnaryExpr(int i) throws JaxenException {
        if (i != 0) {
            push(getXPathFactory().createUnaryExpr((Expr) pop(), i));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endUnionExpr(boolean z) throws JaxenException {
        if (z) {
            Expr expr = (Expr) pop();
            push(getXPathFactory().createUnionExpr(expr, (Expr) pop()));
        }
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void number(int i) throws JaxenException {
        push(getXPathFactory().createNumberExpr(i));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void number(double d) throws JaxenException {
        push(getXPathFactory().createNumberExpr(d));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void literal(String str) throws JaxenException {
        push(getXPathFactory().createLiteralExpr(str));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void variableReference(String str, String str2) throws JaxenException {
        push(getXPathFactory().createVariableReferenceExpr(str, str2));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void startFunction(String str, String str2) throws JaxenException {
        pushFrame();
        push(getXPathFactory().createFunctionCallExpr(str, str2));
    }

    @Override // org.jaxen.saxpath.XPathHandler
    public void endFunction() {
        FunctionCallExpr functionCallExpr = (FunctionCallExpr) peekFrame().removeFirst();
        addParameters(functionCallExpr, popFrame().iterator());
        push(functionCallExpr);
    }

    protected void addParameters(FunctionCallExpr functionCallExpr, Iterator it2) {
        while (it2.hasNext()) {
            functionCallExpr.addParameter((Expr) it2.next());
        }
    }

    protected int stackSize() {
        return peekFrame().size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void push(Object obj) {
        peekFrame().addLast(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object pop() {
        return peekFrame().removeLast();
    }

    protected boolean canPop() {
        return peekFrame().size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void pushFrame() {
        this.stack.addLast(new LinkedList());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LinkedList popFrame() {
        return (LinkedList) this.stack.removeLast();
    }

    protected LinkedList peekFrame() {
        return (LinkedList) this.stack.getLast();
    }
}
