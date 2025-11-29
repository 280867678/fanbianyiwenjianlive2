package org.jsoup.select;

import com.seven.movie.commonres.utils.CommonUtils;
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

/* loaded from: classes14.dex */
public class QueryParser {
    private List<Evaluator> evals = new ArrayList();
    private String query;

    /* renamed from: tq */
    private TokenQueue f4666tq;
    private static final String[] combinators = {CommonUtils.COMMA_STR, ">", Marker.ANY_NON_NULL_MARKER, "~", ConstantUtils.PLACEHOLDER_STR_ONE};
    private static final String[] AttributeEvals = {"=", "!=", "^=", "$=", "*=", "~="};
    private static final Pattern NTH_AB = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    private static final Pattern NTH_B = Pattern.compile("([+-])?(\\d+)");

    private QueryParser(String str) {
        Validate.notEmpty(str);
        String trim = str.trim();
        this.query = trim;
        this.f4666tq = new TokenQueue(trim);
    }

    public static Evaluator parse(String str) {
        try {
            return new QueryParser(str).parse();
        } catch (IllegalArgumentException e) {
            throw new Selector.SelectorParseException(e.getMessage(), new Object[0]);
        }
    }

    Evaluator parse() {
        this.f4666tq.consumeWhitespace();
        if (this.f4666tq.matchesAny(combinators)) {
            this.evals.add(new StructuralEvaluator.Root());
            combinator(this.f4666tq.consume());
        } else {
            findElements();
        }
        while (!this.f4666tq.isEmpty()) {
            boolean consumeWhitespace = this.f4666tq.consumeWhitespace();
            if (this.f4666tq.matchesAny(combinators)) {
                combinator(this.f4666tq.consume());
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void combinator(char c) {
        boolean z;
        Evaluator evaluator;
        Evaluator evaluator2;
        CombiningEvaluator.And and;
        this.f4666tq.consumeWhitespace();
        Evaluator parse = parse(consumeSubQuery());
        if (this.evals.size() == 1) {
            evaluator2 = this.evals.get(0);
            if ((evaluator2 instanceof CombiningEvaluator.C9989Or) && c != ',') {
                evaluator2 = ((CombiningEvaluator.C9989Or) evaluator2).rightMostEvaluator();
                z = true;
                evaluator = evaluator2;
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
                } else if (evaluator2 instanceof CombiningEvaluator.C9989Or) {
                    CombiningEvaluator.C9989Or or = (CombiningEvaluator.C9989Or) evaluator2;
                    or.add(parse);
                    and = or;
                } else {
                    CombiningEvaluator.C9989Or or2 = new CombiningEvaluator.C9989Or();
                    or2.add(evaluator2);
                    or2.add(parse);
                    and = or2;
                }
                if (z) {
                    ((CombiningEvaluator.C9989Or) evaluator).replaceRightMostEvaluator(and);
                    and = evaluator;
                }
                this.evals.add(and);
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
        this.evals.add(and);
    }

    private String consumeSubQuery() {
        StringBuilder borrowBuilder = StringUtil.borrowBuilder();
        while (!this.f4666tq.isEmpty()) {
            if (this.f4666tq.matches("(")) {
                borrowBuilder.append("(");
                borrowBuilder.append(this.f4666tq.chompBalanced('(', ')'));
                borrowBuilder.append(")");
            } else if (this.f4666tq.matches("[")) {
                borrowBuilder.append("[");
                borrowBuilder.append(this.f4666tq.chompBalanced('[', ']'));
                borrowBuilder.append("]");
            } else if (this.f4666tq.matchesAny(combinators)) {
                break;
            } else {
                borrowBuilder.append(this.f4666tq.consume());
            }
        }
        return StringUtil.releaseBuilder(borrowBuilder);
    }

    private void findElements() {
        if (this.f4666tq.matchChomp("#")) {
            byId();
        } else if (this.f4666tq.matchChomp(".")) {
            byClass();
        } else if (this.f4666tq.matchesWord() || this.f4666tq.matches("*|")) {
            byTag();
        } else if (this.f4666tq.matches("[")) {
            byAttribute();
        } else if (this.f4666tq.matchChomp("*")) {
            allElements();
        } else if (this.f4666tq.matchChomp(":lt(")) {
            indexLessThan();
        } else if (this.f4666tq.matchChomp(":gt(")) {
            indexGreaterThan();
        } else if (this.f4666tq.matchChomp(":eq(")) {
            indexEquals();
        } else if (this.f4666tq.matches(":has(")) {
            has();
        } else if (this.f4666tq.matches(":contains(")) {
            contains(false);
        } else if (this.f4666tq.matches(":containsOwn(")) {
            contains(true);
        } else if (this.f4666tq.matches(":containsData(")) {
            containsData();
        } else if (this.f4666tq.matches(":matches(")) {
            matches(false);
        } else if (this.f4666tq.matches(":matchesOwn(")) {
            matches(true);
        } else if (this.f4666tq.matches(":not(")) {
            not();
        } else if (this.f4666tq.matchChomp(":nth-child(")) {
            cssNthChild(false, false);
        } else if (this.f4666tq.matchChomp(":nth-last-child(")) {
            cssNthChild(true, false);
        } else if (this.f4666tq.matchChomp(":nth-of-type(")) {
            cssNthChild(false, true);
        } else if (this.f4666tq.matchChomp(":nth-last-of-type(")) {
            cssNthChild(true, true);
        } else if (this.f4666tq.matchChomp(":first-child")) {
            this.evals.add(new Evaluator.IsFirstChild());
        } else if (this.f4666tq.matchChomp(":last-child")) {
            this.evals.add(new Evaluator.IsLastChild());
        } else if (this.f4666tq.matchChomp(":first-of-type")) {
            this.evals.add(new Evaluator.IsFirstOfType());
        } else if (this.f4666tq.matchChomp(":last-of-type")) {
            this.evals.add(new Evaluator.IsLastOfType());
        } else if (this.f4666tq.matchChomp(":only-child")) {
            this.evals.add(new Evaluator.IsOnlyChild());
        } else if (this.f4666tq.matchChomp(":only-of-type")) {
            this.evals.add(new Evaluator.IsOnlyOfType());
        } else if (this.f4666tq.matchChomp(":empty")) {
            this.evals.add(new Evaluator.IsEmpty());
        } else if (this.f4666tq.matchChomp(":root")) {
            this.evals.add(new Evaluator.IsRoot());
        } else if (this.f4666tq.matchChomp(":matchText")) {
            this.evals.add(new Evaluator.MatchText());
        } else {
            throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.query, this.f4666tq.remainder());
        }
    }

    private void byId() {
        String consumeCssIdentifier = this.f4666tq.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.evals.add(new Evaluator.C9990Id(consumeCssIdentifier));
    }

    private void byClass() {
        String consumeCssIdentifier = this.f4666tq.consumeCssIdentifier();
        Validate.notEmpty(consumeCssIdentifier);
        this.evals.add(new Evaluator.Class(consumeCssIdentifier.trim()));
    }

    private void byTag() {
        String normalize = Normalizer.normalize(this.f4666tq.consumeElementSelector());
        Validate.notEmpty(normalize);
        if (normalize.startsWith("*|")) {
            this.evals.add(new CombiningEvaluator.C9989Or(new Evaluator.Tag(normalize), new Evaluator.TagEndsWith(normalize.replace("*|", ":"))));
            return;
        }
        if (normalize.contains("|")) {
            normalize = normalize.replace("|", ":");
        }
        this.evals.add(new Evaluator.Tag(normalize));
    }

    private void byAttribute() {
        TokenQueue tokenQueue = new TokenQueue(this.f4666tq.chompBalanced('[', ']'));
        String consumeToAny = tokenQueue.consumeToAny(AttributeEvals);
        Validate.notEmpty(consumeToAny);
        tokenQueue.consumeWhitespace();
        if (tokenQueue.isEmpty()) {
            if (consumeToAny.startsWith("^")) {
                this.evals.add(new Evaluator.AttributeStarting(consumeToAny.substring(1)));
            } else {
                this.evals.add(new Evaluator.Attribute(consumeToAny));
            }
        } else if (tokenQueue.matchChomp("=")) {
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
        String normalize = Normalizer.normalize(this.f4666tq.chompTo(")"));
        Matcher matcher = NTH_AB.matcher(normalize);
        Matcher matcher2 = NTH_B.matcher(normalize);
        int i = 2;
        int i2 = 0;
        if ("odd".equals(normalize)) {
            i2 = 1;
        } else if (!"even".equals(normalize)) {
            if (matcher.matches()) {
                i = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                if (matcher.group(4) != null) {
                    i2 = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                }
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
        String trim = this.f4666tq.chompTo(")").trim();
        Validate.isTrue(StringUtil.isNumeric(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    private void has() {
        this.f4666tq.consume(":has");
        String chompBalanced = this.f4666tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":has(el) subselect must not be empty");
        this.evals.add(new StructuralEvaluator.Has(parse(chompBalanced)));
    }

    private void contains(boolean z) {
        this.f4666tq.consume(z ? ":containsOwn" : ":contains");
        String unescape = TokenQueue.unescape(this.f4666tq.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":contains(text) query must not be empty");
        if (z) {
            this.evals.add(new Evaluator.ContainsOwnText(unescape));
        } else {
            this.evals.add(new Evaluator.ContainsText(unescape));
        }
    }

    private void containsData() {
        this.f4666tq.consume(":containsData");
        String unescape = TokenQueue.unescape(this.f4666tq.chompBalanced('(', ')'));
        Validate.notEmpty(unescape, ":containsData(text) query must not be empty");
        this.evals.add(new Evaluator.ContainsData(unescape));
    }

    private void matches(boolean z) {
        this.f4666tq.consume(z ? ":matchesOwn" : ":matches");
        String chompBalanced = this.f4666tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":matches(regex) query must not be empty");
        if (z) {
            this.evals.add(new Evaluator.MatchesOwn(Pattern.compile(chompBalanced)));
        } else {
            this.evals.add(new Evaluator.Matches(Pattern.compile(chompBalanced)));
        }
    }

    private void not() {
        this.f4666tq.consume(":not");
        String chompBalanced = this.f4666tq.chompBalanced('(', ')');
        Validate.notEmpty(chompBalanced, ":not(selector) subselect must not be empty");
        this.evals.add(new StructuralEvaluator.Not(parse(chompBalanced)));
    }
}
