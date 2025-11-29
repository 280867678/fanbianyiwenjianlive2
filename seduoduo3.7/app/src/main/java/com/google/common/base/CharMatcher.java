package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes.dex */
public abstract class CharMatcher implements Predicate<Character> {

    /* renamed from: com.google.common.base.CharMatcher$1 */
    /* loaded from: classes.dex */
    public class C34581 extends NegatedFastMatcher {

        /* renamed from: b */
        public final /* synthetic */ String f24354b;

        @Override // com.google.common.base.CharMatcher.Negated, com.google.common.base.CharMatcher
        public String toString() {
            return this.f24354b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class And extends CharMatcher {

        /* renamed from: a */
        public final CharMatcher f24355a;

        /* renamed from: b */
        public final CharMatcher f24356b;

        public And(CharMatcher charMatcher, CharMatcher charMatcher2) {
            Preconditions.m19035a(charMatcher);
            this.f24355a = charMatcher;
            Preconditions.m19035a(charMatcher2);
            this.f24356b = charMatcher2;
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return this.f24355a.mo18992d(c) && this.f24356b.mo18992d(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.f24355a + ", " + this.f24356b + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Any extends NamedFastMatcher {

        /* renamed from: b */
        public static final Any f24357b = new Any();

        public Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public int mo19109a(CharSequence charSequence, int i) {
            int length = charSequence.length();
            Preconditions.m19022b(i, length);
            if (i == length) {
                return -1;
            }
            return i;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public int mo19107b(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: c */
        public boolean mo19106c(CharSequence charSequence) {
            Preconditions.m19035a(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo19105d(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return CharMatcher.m19115f();
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public CharMatcher mo19108b(CharMatcher charMatcher) {
            Preconditions.m19035a(charMatcher);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public CharMatcher mo19110a(CharMatcher charMatcher) {
            Preconditions.m19035a(charMatcher);
            return charMatcher;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class AnyOf extends CharMatcher {

        /* renamed from: a */
        public final char[] f24358a;

        public AnyOf(CharSequence charSequence) {
            this.f24358a = charSequence.toString().toCharArray();
            Arrays.sort(this.f24358a);
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Arrays.binarySearch(this.f24358a, c) >= 0;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.f24358a) {
                sb.append(CharMatcher.m19117e(c));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    private static final class Ascii extends NamedFastMatcher {

        /* renamed from: b */
        public static final Ascii f24359b = new Ascii();

        public Ascii() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return c <= 127;
        }
    }

    @GwtIncompatible
    /* loaded from: classes.dex */
    private static final class BitSetMatcher extends NamedFastMatcher {

        /* renamed from: b */
        public final BitSet f24360b;

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return this.f24360b.get(c);
        }
    }

    /* loaded from: classes.dex */
    private static final class BreakingWhitespace extends CharMatcher {

        /* renamed from: a */
        public static final CharMatcher f24361a = new BreakingWhitespace();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            if (!(c == ' ' || c == 133 || c == 5760)) {
                if (c == 8199) {
                    return false;
                }
                if (!(c == 8287 || c == 12288 || c == 8232 || c == 8233)) {
                    switch (c) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c >= 8192 && c <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* loaded from: classes.dex */
    private static final class Digit extends RangesMatcher {

        /* renamed from: d */
        public static final Digit f24362d = new Digit();

        public Digit() {
            super("CharMatcher.digit()", m19112i(), m19113h());
        }

        /* renamed from: h */
        public static char[] m19113h() {
            char[] cArr = new char[37];
            for (int i = 0; i < 37; i++) {
                cArr[i] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦\u0de6๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐\ua9f0꩐꯰０".charAt(i) + '\t');
            }
            return cArr;
        }

        /* renamed from: i */
        public static char[] m19112i() {
            return "0٠۰߀०০੦૦୦௦౦೦൦\u0de6๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐\ua9f0꩐꯰０".toCharArray();
        }
    }

    /* loaded from: classes.dex */
    static abstract class FastMatcher extends CharMatcher {
        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return new NegatedFastMatcher(this);
        }
    }

    /* loaded from: classes.dex */
    private static final class ForPredicate extends CharMatcher {

        /* renamed from: a */
        public final Predicate<? super Character> f24363a;

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public boolean apply(Character ch) {
            Predicate<? super Character> predicate = this.f24363a;
            Preconditions.m19035a(ch);
            return predicate.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return this.f24363a.apply(Character.valueOf(c));
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.f24363a + ")";
        }
    }

    /* loaded from: classes.dex */
    private static final class InRange extends FastMatcher {

        /* renamed from: a */
        public final char f24364a;

        /* renamed from: b */
        public final char f24365b;

        public InRange(char c, char c2) {
            Preconditions.m19032a(c2 >= c);
            this.f24364a = c;
            this.f24365b = c2;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return this.f24364a <= c && c <= this.f24365b;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.m19117e(this.f24364a) + "', '" + CharMatcher.m19117e(this.f24365b) + "')";
        }
    }

    /* loaded from: classes.dex */
    private static final class Invisible extends RangesMatcher {

        /* renamed from: d */
        public static final Invisible f24366d = new Invisible();

        public Invisible() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.common.base.CharMatcher$Is */
    /* loaded from: classes.dex */
    public static final class C3459Is extends FastMatcher {

        /* renamed from: a */
        public final char f24367a;

        public C3459Is(char c) {
            this.f24367a = c;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public CharMatcher mo19110a(CharMatcher charMatcher) {
            return charMatcher.mo18992d(this.f24367a) ? this : CharMatcher.m19115f();
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public CharMatcher mo19108b(CharMatcher charMatcher) {
            return charMatcher.mo18992d(this.f24367a) ? charMatcher : CharMatcher.super.mo19108b(charMatcher);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return c == this.f24367a;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return CharMatcher.m19119c(this.f24367a);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.m19117e(this.f24367a) + "')";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class IsEither extends FastMatcher {

        /* renamed from: a */
        public final char f24368a;

        /* renamed from: b */
        public final char f24369b;

        public IsEither(char c, char c2) {
            this.f24368a = c;
            this.f24369b = c2;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return c == this.f24368a || c == this.f24369b;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.m19117e(this.f24368a) + CharMatcher.m19117e(this.f24369b) + "\")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class IsNot extends FastMatcher {

        /* renamed from: a */
        public final char f24370a;

        public IsNot(char c) {
            this.f24370a = c;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public CharMatcher mo19110a(CharMatcher charMatcher) {
            return charMatcher.mo18992d(this.f24370a) ? CharMatcher.super.mo19110a(charMatcher) : charMatcher;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public CharMatcher mo19108b(CharMatcher charMatcher) {
            return charMatcher.mo18992d(this.f24370a) ? CharMatcher.m19127a() : this;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return c != this.f24370a;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return CharMatcher.m19122b(this.f24370a);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.m19117e(this.f24370a) + "')";
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaDigit extends CharMatcher {

        /* renamed from: a */
        public static final JavaDigit f24371a = new JavaDigit();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Character.isDigit(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaIsoControl extends NamedFastMatcher {

        /* renamed from: b */
        public static final JavaIsoControl f24372b = new JavaIsoControl();

        public JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return c <= 31 || (c >= 127 && c <= 159);
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaLetter extends CharMatcher {

        /* renamed from: a */
        public static final JavaLetter f24373a = new JavaLetter();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Character.isLetter(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaLetterOrDigit extends CharMatcher {

        /* renamed from: a */
        public static final JavaLetterOrDigit f24374a = new JavaLetterOrDigit();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Character.isLetterOrDigit(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaLowerCase extends CharMatcher {

        /* renamed from: a */
        public static final JavaLowerCase f24375a = new JavaLowerCase();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Character.isLowerCase(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* loaded from: classes.dex */
    private static final class JavaUpperCase extends CharMatcher {

        /* renamed from: a */
        public static final JavaUpperCase f24376a = new JavaUpperCase();

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return Character.isUpperCase(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* loaded from: classes.dex */
    static abstract class NamedFastMatcher extends FastMatcher {

        /* renamed from: a */
        public final String f24377a;

        public NamedFastMatcher(String str) {
            Preconditions.m19035a(str);
            this.f24377a = str;
        }

        @Override // com.google.common.base.CharMatcher
        public final String toString() {
            return this.f24377a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Negated extends CharMatcher {

        /* renamed from: a */
        public final CharMatcher f24378a;

        public Negated(CharMatcher charMatcher) {
            Preconditions.m19035a(charMatcher);
            this.f24378a = charMatcher;
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: c */
        public boolean mo19106c(CharSequence charSequence) {
            return this.f24378a.mo19105d(charSequence);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return !this.f24378a.mo18992d(c);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return this.f24378a;
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f24378a + ".negate()";
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo19105d(CharSequence charSequence) {
            return this.f24378a.mo19106c(charSequence);
        }
    }

    /* loaded from: classes.dex */
    static class NegatedFastMatcher extends Negated {
        public NegatedFastMatcher(CharMatcher charMatcher) {
            super(charMatcher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class None extends NamedFastMatcher {

        /* renamed from: b */
        public static final None f24379b = new None();

        public None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public int mo19109a(CharSequence charSequence, int i) {
            Preconditions.m19022b(i, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public int mo19107b(CharSequence charSequence) {
            Preconditions.m19035a(charSequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: c */
        public boolean mo19106c(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo19105d(CharSequence charSequence) {
            Preconditions.m19035a(charSequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        /* renamed from: e */
        public CharMatcher mo19104e() {
            return CharMatcher.m19127a();
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: b */
        public CharMatcher mo19108b(CharMatcher charMatcher) {
            Preconditions.m19035a(charMatcher);
            return charMatcher;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: a */
        public CharMatcher mo19110a(CharMatcher charMatcher) {
            Preconditions.m19035a(charMatcher);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.common.base.CharMatcher$Or */
    /* loaded from: classes.dex */
    public static final class C3460Or extends CharMatcher {

        /* renamed from: a */
        public final CharMatcher f24380a;

        /* renamed from: b */
        public final CharMatcher f24381b;

        public C3460Or(CharMatcher charMatcher, CharMatcher charMatcher2) {
            Preconditions.m19035a(charMatcher);
            this.f24380a = charMatcher;
            Preconditions.m19035a(charMatcher2);
            this.f24381b = charMatcher2;
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return this.f24380a.mo18992d(c) || this.f24381b.mo18992d(c);
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.f24380a + ", " + this.f24381b + ")";
        }
    }

    /* loaded from: classes.dex */
    private static class RangesMatcher extends CharMatcher {

        /* renamed from: a */
        public final String f24382a;

        /* renamed from: b */
        public final char[] f24383b;

        /* renamed from: c */
        public final char[] f24384c;

        public RangesMatcher(String str, char[] cArr, char[] cArr2) {
            this.f24382a = str;
            this.f24383b = cArr;
            this.f24384c = cArr2;
            Preconditions.m19032a(cArr.length == cArr2.length);
            int i = 0;
            while (i < cArr.length) {
                Preconditions.m19032a(cArr[i] <= cArr2[i]);
                int i2 = i + 1;
                if (i2 < cArr.length) {
                    Preconditions.m19032a(cArr2[i] < cArr[i2]);
                }
                i = i2;
            }
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return CharMatcher.super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            int binarySearch = Arrays.binarySearch(this.f24383b, c);
            if (binarySearch >= 0) {
                return true;
            }
            int i = (~binarySearch) - 1;
            return i >= 0 && c <= this.f24384c[i];
        }

        @Override // com.google.common.base.CharMatcher
        public String toString() {
            return this.f24382a;
        }
    }

    /* loaded from: classes.dex */
    private static final class SingleWidth extends RangesMatcher {

        /* renamed from: d */
        public static final SingleWidth f24385d = new SingleWidth();

        public SingleWidth() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺\ufdff\ufeffￜ".toCharArray());
        }
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    static final class Whitespace extends NamedFastMatcher {

        /* renamed from: b */
        public static final int f24386b = Integer.numberOfLeadingZeros(31);

        /* renamed from: c */
        public static final Whitespace f24387c = new Whitespace();

        public Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: d */
        public boolean mo18992d(char c) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> f24386b) == c;
        }
    }

    /* renamed from: b */
    public static CharMatcher m19123b() {
        return Ascii.f24359b;
    }

    /* renamed from: c */
    public static CharMatcher m19120c() {
        return JavaIsoControl.f24372b;
    }

    @Deprecated
    /* renamed from: d */
    public static CharMatcher m19118d() {
        return JavaLetterOrDigit.f24374a;
    }

    /* renamed from: e */
    public static CharMatcher m19116e(CharSequence charSequence) {
        return m19124a(charSequence).mo19104e();
    }

    /* renamed from: f */
    public static CharMatcher m19115f() {
        return None.f24379b;
    }

    /* renamed from: g */
    public static CharMatcher m19114g() {
        return Whitespace.f24387c;
    }

    /* renamed from: d */
    public abstract boolean mo18992d(char c);

    public String toString() {
        return super.toString();
    }

    /* renamed from: a */
    public static CharMatcher m19127a() {
        return Any.f24357b;
    }

    /* renamed from: b */
    public static CharMatcher m19122b(char c) {
        return new C3459Is(c);
    }

    /* renamed from: c */
    public static CharMatcher m19119c(char c) {
        return new IsNot(c);
    }

    /* renamed from: d */
    public boolean mo19105d(CharSequence charSequence) {
        return mo19107b(charSequence) == -1;
    }

    /* renamed from: e */
    public CharMatcher mo19104e() {
        return new Negated(this);
    }

    /* renamed from: a */
    public static CharMatcher m19124a(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return m19115f();
        }
        if (length == 1) {
            return m19122b(charSequence.charAt(0));
        }
        if (length != 2) {
            return new AnyOf(charSequence);
        }
        return m19121b(charSequence.charAt(0), charSequence.charAt(1));
    }

    /* renamed from: e */
    public static String m19117e(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: b */
    public CharMatcher mo19108b(CharMatcher charMatcher) {
        return new C3460Or(this, charMatcher);
    }

    /* renamed from: c */
    public boolean mo19106c(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo18992d(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public int mo19107b(CharSequence charSequence) {
        return mo19109a(charSequence, 0);
    }

    /* renamed from: b */
    public static IsEither m19121b(char c, char c2) {
        return new IsEither(c, c2);
    }

    /* renamed from: a */
    public static CharMatcher m19125a(char c, char c2) {
        return new InRange(c, c2);
    }

    /* renamed from: a */
    public CharMatcher mo19110a(CharMatcher charMatcher) {
        return new And(this, charMatcher);
    }

    /* renamed from: a */
    public int mo19109a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        Preconditions.m19022b(i, length);
        while (i < length) {
            if (mo18992d(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Deprecated
    /* renamed from: a */
    public boolean apply(Character ch) {
        return mo18992d(ch.charValue());
    }
}
