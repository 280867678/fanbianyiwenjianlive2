package kotlin.reflect.jvm.internal.impl.util;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class OperatorNameConventions {
    @NotNull
    @JvmField
    public static final Name AND;
    @NotNull
    @JvmField
    public static final Set<Name> ASSIGNMENT_OPERATIONS = SetsKt__SetsKt.setOf(TIMES_ASSIGN, DIV_ASSIGN, MOD_ASSIGN, REM_ASSIGN, PLUS_ASSIGN, MINUS_ASSIGN);
    @NotNull
    @JvmField
    public static final Set<Name> BINARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(TIMES, PLUS, MINUS, DIV, MOD, REM, RANGE_TO);
    @NotNull
    @JvmField
    public static final Name COMPARE_TO;
    @NotNull
    @JvmField
    public static final Regex COMPONENT_REGEX = new Regex("component\\d+");
    @NotNull
    @JvmField
    public static final Name CONTAINS;
    @NotNull
    @JvmField
    public static final Name DEC;
    @NotNull
    @JvmField
    public static final Set<Name> DELEGATED_PROPERTY_OPERATORS = SetsKt__SetsKt.setOf(GET_VALUE, SET_VALUE, PROVIDE_DELEGATE);
    @NotNull
    @JvmField
    public static final Name DIV;
    @NotNull
    @JvmField
    public static final Name DIV_ASSIGN;
    @NotNull
    @JvmField
    public static final Name EQUALS;
    @NotNull
    @JvmField
    public static final Name GET;
    @NotNull
    @JvmField
    public static final Name GET_VALUE;
    @NotNull
    @JvmField
    public static final Name HAS_NEXT;
    @NotNull
    @JvmField
    public static final Name INC;
    public static final OperatorNameConventions INSTANCE = new OperatorNameConventions();
    @NotNull
    @JvmField
    public static final Name INVOKE;
    @NotNull
    @JvmField
    public static final Name ITERATOR;
    @NotNull
    @JvmField
    public static final Name MINUS;
    @NotNull
    @JvmField
    public static final Name MINUS_ASSIGN;
    @NotNull
    @JvmField
    public static final Name MOD;
    @NotNull
    @JvmField
    public static final Name MOD_ASSIGN;
    @NotNull
    @JvmField
    public static final Name NEXT;
    @NotNull
    @JvmField
    public static final Name NOT;
    @NotNull
    @JvmField
    public static final Name OR;
    @NotNull
    @JvmField
    public static final Name PLUS;
    @NotNull
    @JvmField
    public static final Name PLUS_ASSIGN;
    @NotNull
    @JvmField
    public static final Name PROVIDE_DELEGATE;
    @NotNull
    @JvmField
    public static final Name RANGE_TO;
    @NotNull
    @JvmField
    public static final Name REM;
    @NotNull
    @JvmField
    public static final Name REM_ASSIGN;
    @NotNull
    @JvmField
    public static final Name SET;
    @NotNull
    @JvmField
    public static final Name SET_VALUE;
    @NotNull
    @JvmField
    public static final Set<Name> SIMPLE_UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(UNARY_PLUS, UNARY_MINUS, NOT);
    @NotNull
    @JvmField
    public static final Name TIMES;
    @NotNull
    @JvmField
    public static final Name TIMES_ASSIGN;
    @NotNull
    @JvmField
    public static final Name UNARY_MINUS;
    @NotNull
    @JvmField
    public static final Set<Name> UNARY_OPERATION_NAMES = SetsKt__SetsKt.setOf(INC, DEC, UNARY_PLUS, UNARY_MINUS, NOT);
    @NotNull
    @JvmField
    public static final Name UNARY_PLUS;

    static {
        Name identifier = Name.identifier("getValue");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"getValue\")");
        GET_VALUE = identifier;
        identifier = Name.identifier("setValue");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"setValue\")");
        SET_VALUE = identifier;
        identifier = Name.identifier("provideDelegate");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"provideDelegate\")");
        PROVIDE_DELEGATE = identifier;
        identifier = Name.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"equals\")");
        EQUALS = identifier;
        identifier = Name.identifier("compareTo");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"compareTo\")");
        COMPARE_TO = identifier;
        identifier = Name.identifier("contains");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"contains\")");
        CONTAINS = identifier;
        identifier = Name.identifier("invoke");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"invoke\")");
        INVOKE = identifier;
        identifier = Name.identifier("iterator");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"iterator\")");
        ITERATOR = identifier;
        identifier = Name.identifier("get");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"get\")");
        GET = identifier;
        identifier = Name.identifier("set");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"set\")");
        SET = identifier;
        identifier = Name.identifier("next");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"next\")");
        NEXT = identifier;
        identifier = Name.identifier("hasNext");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"hasNext\")");
        HAS_NEXT = identifier;
        identifier = Name.identifier("and");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"and\")");
        AND = identifier;
        identifier = Name.identifier("or");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"or\")");
        OR = identifier;
        identifier = Name.identifier("inc");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"inc\")");
        INC = identifier;
        identifier = Name.identifier("dec");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"dec\")");
        DEC = identifier;
        identifier = Name.identifier("plus");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"plus\")");
        PLUS = identifier;
        identifier = Name.identifier("minus");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"minus\")");
        MINUS = identifier;
        identifier = Name.identifier("not");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"not\")");
        NOT = identifier;
        identifier = Name.identifier("unaryMinus");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"unaryMinus\")");
        UNARY_MINUS = identifier;
        identifier = Name.identifier("unaryPlus");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"unaryPlus\")");
        UNARY_PLUS = identifier;
        identifier = Name.identifier("times");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"times\")");
        TIMES = identifier;
        identifier = Name.identifier(TtmlNode.TAG_DIV);
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"div\")");
        DIV = identifier;
        identifier = Name.identifier("mod");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"mod\")");
        MOD = identifier;
        identifier = Name.identifier("rem");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"rem\")");
        REM = identifier;
        identifier = Name.identifier("rangeTo");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"rangeTo\")");
        RANGE_TO = identifier;
        identifier = Name.identifier("timesAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"timesAssign\")");
        TIMES_ASSIGN = identifier;
        identifier = Name.identifier("divAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"divAssign\")");
        DIV_ASSIGN = identifier;
        identifier = Name.identifier("modAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"modAssign\")");
        MOD_ASSIGN = identifier;
        identifier = Name.identifier("remAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"remAssign\")");
        REM_ASSIGN = identifier;
        identifier = Name.identifier("plusAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"plusAssign\")");
        PLUS_ASSIGN = identifier;
        identifier = Name.identifier("minusAssign");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"minusAssign\")");
        MINUS_ASSIGN = identifier;
    }

    private OperatorNameConventions() {
    }
}
