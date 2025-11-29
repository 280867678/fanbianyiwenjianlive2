package org.jsoup.select;

import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.CombiningEvaluator;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;
import org.jsoup.select.StructuralEvaluator;
import org.slf4j.Marker;

public class QueryParser {
    private static final String[] AttributeEvals = {SimpleComparison.EQUAL_TO_OPERATION, "!=", "^=", "$=", "*=", "~="};
    private static final Pattern NTH_AB = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    private static final Pattern NTH_B = Pattern.compile("([+-])?(\\d+)");
    private static final String[] combinators = {",", SimpleComparison.GREATER_THAN_OPERATION, Marker.ANY_NON_NULL_MARKER, "~", ConstantUtils.PLACEHOLDER_STR_ONE};
    private List<Evaluator> evals = new ArrayList();
    private String query;

    /* renamed from: tq */
    private TokenQueue f3050tq;

    private QueryParser(String str) {
        Validate.notEmpty(str);
        String trim = str.trim();
        this.query = trim;
        this.f3050tq = new TokenQueue(trim);
    }

    public static Evaluator parse(String str) {
        try {
            return new QueryParser(str).parse();
        } catch (IllegalArgumentException e) {
            throw new Selector.SelectorParseException(e.getMessage(), new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    public Evaluator parse() {
        this.f3050tq.consumeWhitespace();
        if (this.f3050tq.matchesAny(combinators)) {
            this.evals.add(new StructuralEvaluator.Root());
            combinator(this.f3050tq.consume());
        } else {
            findElements();
        }
        while (!this.f3050tq.isEmpty()) {
            boolean consumeWhitespace = this.f3050tq.consumeWhitespace();
            if (this.f3050tq.matchesAny(combinators)) {
                combinator(this.f3050tq.consume());
            } else if (consumeWhitespace) {
                combinator(' ');
            } else {
                findElements();
            }
        }
        if (this.evals.size() == 1) {
            return this.evals.get(0);
        }
        return new CombiningEvaluator.And(this.evals);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x00ae */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.util.List<org.jsoup.select.Evaluator> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b0  */
    private void combinator(char c) {
        boolean z;
        Evaluator evaluator;
        Evaluator evaluator2;
        CombiningEvaluator.And and;
        this.f3050tq.consumeWhitespace();
        Evaluator parse = parse(consumeSubQuery());
        if (this.evals.size() == 1) {
            evaluator2 = this.evals.get(0);
            if ((evaluator2 instanceof CombiningEvaluator.C5124Or) && c != ',') {
                z = true;
                evaluator = evaluator2;
                evaluator2 = ((CombiningEvaluator.C5124Or) evaluator2).rightMostEvaluator();
                this.evals.clear();
                if (c != '>') {
                    and = new CombiningEvaluator.And(parse, new StructuralEvaluator.ImmediateParent(evaluator2));
                } else if (c == ' ') {
                    and = new CombiningEvaluator.And(parse, new StructuralEvaluator.Parent(evaluator2));
                } else if (c == '+') {
                    and = new CombiningEvaluator.And(parse, new StructuralEvaluator.ImmediatePreviousSibling(evaluator2));
                } else if (c == '~') {
                    and = new CombiningEvaluator.And(parse, new StructuralEvaluator.PreviousSibling(evaluator2));
                } else if (c != ',') {
                    throw new Selector.SelectorParseException("Unknown combinator: " + c, new Object[0]);
                } else if (evaluator2 instanceof CombiningEvaluator.C5124Or) {
                    CombiningEvaluator.C5124Or or = (CombiningEvaluator.C5124Or) evaluator2;
                    or.add(parse);
                    and = or;
                } else {
                    CombiningEvaluator.C5124Or or2 = new CombiningEvaluator.C5124Or();
                    or2.add(evaluator2);
                    or2.add(parse);
                    and = or2;
                }
                if (z) {
                    ((CombiningEvaluator.C5124Or) evaluator).replaceRightMostEvaluator(and);
                    and = evaluator;
                }
                this.evals.add(and == 1 ? 1 : 0);
            }
        } else {
            evaluator2 = new CombiningEvaluator.And(this.evals);
        }
        evaluator = evaluator2;
        z = false;
        this.evals.clear();
        if (c != '>') {
        }
        if (z) {
        }
        this.evals.add(and == 1 ? 1 : 0);
    }

    private String consumeSubQuery() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!this.f3050tq.isEmpty()) {
            if (this.f3050tq.matches("(")) {
                borrowBuilder.append("(");
                borrowBuilder.append(this.f3050tq.chompBalanced('(', ')'));
                borrowBuilder.append(")");
            } else if (this.f3050tq.matches("[")) {
                borrowBuilder.append("[");
                borrowBuilder.append(this.f3050tq.chompBalanced('[', ']'));
                borrowBuilder.append("]");
            } else if (this.f3050tq.matchesAny(combinators)) {
                break;
            } else {
                borrowBuilder.append(this.f3050tq.consume());
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    private void findElements() {
        if (this.f3050tq.matchChomp("#")) {
            byId();
        } else if (this.f3050tq.matchChomp(".")) {
            byClass();
        } else if (this.f3050tq.matchesWord() || this.f3050tq.matches("*|")) {
            byTag();
        } else if (this.f3050tq.matches("[")) {
            byAttribute();
        } else if (this.f3050tq.matchChomp(Marker.ANY_MARKER)) {
            allElements();
        } else if (this.f3050tq.matchChomp(":lt(")) {
            indexLessThan();
        } else if (this.f3050tq.matchChomp(":gt(")) {
            indexGreaterThan();
        } else if (this.f3050tq.matchChomp(":eq(")) {
            indexEquals();
        } else if (this.f3050tq.matches(":has(")) {
            has();
        } else if (this.f3050tq.matches(":contains(")) {
            contains(false);
        } else if (this.f3050tq.matches(":containsOwn(")) {
            contains(true);
        } else if (this.f3050tq.matches(":containsData(")) {
            containsData();
        } else if (this.f3050tq.matches(":matches(")) {
            matches(false);
        } else if (this.f3050tq.matches(":matchesOwn(")) {
            matches(true);
        } else if (this.f3050tq.matches(":not(")) {
            not();
        } else if (this.f3050tq.matchChomp(":nth-child(")) {
            cssNthChild(false, false);
        } else if (this.f3050tq.matchChomp(":nth-last-child(")) {
            cssNthChild(true, false);
        } else if (this.f3050tq.matchChomp(":nth-of-type(")) {
            cssNthChild(false, true);
        } else if (this.f3050tq.matchChomp(":nth-last-of-type(")) {
            cssNthChild(true, true);
        } else if (this.f3050tq.matchChomp(":first-child")) {
            this.evals.add(new Evaluator.IsFirstChild());
        } else if (this.f3050tq.matchChomp(":last-child")) {
            this.evals.add(new Evaluator.IsLastChild());
        } else if (this.f3050tq.matchChomp(":first-of-type")) {
            this.evals.add(new Evaluator.IsFirstOfType());
        } else if (this.f3050tq.matchChomp(":last-of-type")) {
            this.evals.add(new Evaluator.IsLastOfType());
        } else if (this.f3050tq.matchChomp(":only-child")) {
            this.evals.add(new Evaluator.IsOnlyChild());
        } else if (this.f3050tq.matchChomp(":only-of-type")) {
            this.evals.add(new Evaluator.IsOnlyOfType());
        } else if (this.f3050tq.matchChomp(":empty")) {
            this.evals.add(new Evaluator.IsEmpty());
        } else if (this.f3050tq.matchChomp(":root")) {
            this.evals.add(new Evaluator.IsRoot());
        } else if (this.f3050tq.matchChomp(":matchText")) {
            this.evals.add(new Evaluator.MatchText());
        } else {
            throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.query, this.f3050tq.remainder());
        }
    }

    private void byId() {
        String consumeCssIdentifier = this.f3050tq.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.evals.add(new Evaluator.C5125Id(consumeCssIdentifier));
    }

    private void byClass() {
        String consumeCssIdentifier = this.f3050tq.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.evals.add(new Evaluator.Class(consumeCssIdentifier.trim()));
    }

    private void byTag() {
        String normalize = Normalizer.normalize(this.f3050tq.consumeElementSelector());
        Validate.notEmpty(normalize);
        if (normalize.startsWith("*|")) {
            this.evals.add(new CombiningEvaluator.C5124Or(new Evaluator.Tag(normalize), new Evaluator.TagEndsWith(normalize.replace("*|", ":"))));
            return;
        }
        if (normalize.contains("|")) {
            normalize = normalize.replace("|", ":");
        }
        this.evals.add(new Evaluator.Tag(normalize));
    }

    private void byAttribute() {
        TokenQueue tokenQueue = new TokenQueue(this.f3050tq.chompBalanced('[', ']'));
        String consumeToAny = tokenQueue.consumeToAny(AttributeEvals);
        Validate.notEmpty(consumeToAny);
        tokenQueue.consumeWhitespace();
        if (tokenQueue.isEmpty()) {
            if (consumeToAny.startsWith("^")) {
                this.evals.add(new Evaluator.AttributeStarting(consumeToAny.substring(1)));
            } else {
                this.evals.add(new Evaluator.Attribute(consumeToAny));
            }
        } else if (tokenQueue.matchChomp(SimpleComparison.EQUAL_TO_OPERATION)) {
            this.evals.add(new Evaluator.AttributeWithValue(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("!=")) {
            this.evals.add(new Evaluator.AttributeWithValueNot(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("^=")) {
            this.evals.add(new Evaluator.AttributeWithValueStarting(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("$=")) {
            this.evals.add(new Evaluator.AttributeWithValueEnding(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("*=")) {
            this.evals.add(new Evaluator.AttributeWithValueContaining(consumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("~=")) {
            this.evals.add(new Evaluator.AttributeWithValueMatching(consumeToAny, Pattern.compile(tokenQueue.remainder())));
        } else {
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.query, tokenQueue.remainder());
        }
    }

    private void allElements() {
        this.evals.add(new Evaluator.AllElements());
    }

    private void indexLessThan() {
        this.evals.add(new Evaluator.IndexLessThan(consumeIndex()));
    }

    private void indexGreaterThan() {
        this.evals.add(new Evaluator.IndexGreaterThan(consumeIndex()));
    }

    private void indexEquals() {
        this.evals.add(new Evaluator.IndexEquals(consumeIndex()));
    }

    private void cssNthChild(boolean z, boolean z2) {
        String normalize = Normalizer.normalize(this.f3050tq.chompTo(")"));
        Matcher matcher = NTH_AB.matcher(normalize);
        Matcher matcher2 = NTH_B.matcher(normalize);
        int i = 2;
        int i2 = 0;
        if ("odd".equals(normalize)) {
            i2 = 1;
        } else if (!"even".equals(normalize)) {
            if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i2 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
                i = parseInt;
            } else if (matcher2.matches()) {
                i2 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i = 0;
            } else {
                throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", normalize);
            }
        }
        if (z2) {
            if (z) {
                this.evals.add(new Evaluator.IsNthLastOfType(i, i2));
            } else {
                this.evals.add(new Evaluator.IsNthOfType(i, i2));
            }
        } else if (z) {
            this.evals.add(new Evaluator.IsNthLastChild(i, i2));
        } else {
            this.evals.add(new Evaluator.IsNthChild(i, i2));
        }
    }

    private int consumeIndex() {
        String trim = this.f3050tq.chompTo(")").trim();
        Validate.isTrue(StringUtil.isNumeric(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    private void has() {
        this.f3050tq.consume(":has");
        String chompBalanced = this.f3050tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":has(el) subselect must not be empty");
        this.evals.add(new StructuralEvaluator.Has(parse(chompBalanced)));
    }

    private void contains(boolean z) {
        this.f3050tq.consume(z ? ":containsOwn" : ":contains");
        String unescape = TokenQueue.unescape(this.f3050tq.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":contains(text) query must not be empty");
        if (z) {
            this.evals.add(new Evaluator.ContainsOwnText(unescape));
        } else {
            this.evals.add(new Evaluator.ContainsText(unescape));
        }
    }

    private void containsData() {
        this.f3050tq.consume(":containsData");
        String unescape = TokenQueue.unescape(this.f3050tq.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":containsData(text) query must not be empty");
        this.evals.add(new Evaluator.ContainsData(unescape));
    }

    private void matches(boolean z) {
        this.f3050tq.consume(z ? ":matchesOwn" : ":matches");
        String chompBalanced = this.f3050tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":matches(regex) query must not be empty");
        if (z) {
            this.evals.add(new Evaluator.MatchesOwn(Pattern.compile(chompBalanced)));
        } else {
            this.evals.add(new Evaluator.Matches(Pattern.compile(chompBalanced)));
        }
    }

    private void not() {
        this.f3050tq.consume(":not");
        String chompBalanced = this.f3050tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":not(selector) subselect must not be empty");
        this.evals.add(new StructuralEvaluator.Not(parse(chompBalanced)));
    }
}
