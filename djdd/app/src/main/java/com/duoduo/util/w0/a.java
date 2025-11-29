package com.duoduo.util.w0;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import g.c0;
import g.d0;
import g.e;
import g.e0;
import g.f;
import g.s;
import g.x;
import g.y;
import g.z;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: DDHttpClient.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static a f5035b;

    /* renamed from: a  reason: collision with root package name */
    private z f5036a = new z.b().a();

    private a() {
    }

    private z a(int i2) {
        long j2 = i2;
        return new z.b().e(j2, TimeUnit.MINUTES).d(j2, TimeUnit.MINUTES).b(j2, TimeUnit.MINUTES).a();
    }

    /* renamed from: ًًٍٍََُُِِّّْٕٜٖٕٜٕٖٖٟٜٕٔٞٞٝٛٗٝٞٓٓٗٝٓٔٔٙ  reason: not valid java name and contains not printable characters */
    private static int m4129(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1681496956;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَُُُِِِّْْٟٕٟٜٜٙٛٝ٘ٛٓٗ٘ٞٔٛ٘٘ٝٔٛ  reason: not valid java name and contains not printable characters */
    private static String m4130(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45896));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48977));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52364));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void b(String str, f fVar) {
        this.f5036a.a(new c0.a().b(str).a()).a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDHttpClient.java */
    /* renamed from: com.duoduo.util.w0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0115a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f5037a;

        C0115a(f fVar) {
            this.f5037a = fVar;
        }

        /* renamed from: ًٌٍٍَََُُِِّّْْٕٟٟٖٟٕٜٚٚٔٚٙٝٛٚٙٞٞٙٗٞٗٙٝٙ  reason: not valid java name and contains not printable characters */
        private static int m4131(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1846658255);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌُِّّّّْْٕٕٜٟٟٜٟٟٜٕٗٗ٘ٝٙٔٔٗٚٛٞٛٚٙٝٝٗٙ  reason: not valid java name and contains not printable characters */
        private static String m4132(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48979));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43967));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34471));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // g.f
        public void a(e eVar, IOException iOException) {
            f fVar = this.f5037a;
            if (fVar != null) {
                fVar.a(eVar, iOException);
            }
        }

        @Override // g.f
        public void a(e eVar, e0 e0Var) throws IOException {
            f fVar = this.f5037a;
            if (fVar != null) {
                fVar.a(eVar, e0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDHttpClient.java */
    /* loaded from: classes.dex */
    public class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f5039a;

        b(f fVar) {
            this.f5039a = fVar;
        }

        /* renamed from: ًًٌٍٍََُِّّْْٜٜٖٖٜٟٕٕٜٜٟٙٔ٘ٔٗٝٞٗٚٞٔٔٔٝٛٗ  reason: not valid java name and contains not printable characters */
        private static String m4133(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49410));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13989));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63459));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍُُّّْْْْٟٟٕٜٕٟٕٟٜٖٜٚٛٚٙٛٓٞٙٚٞٛٞٗٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4134(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1499577933);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(e eVar, IOException iOException) {
            f fVar = this.f5039a;
            if (fVar != null) {
                fVar.a(eVar, iOException);
            }
        }

        @Override // g.f
        public void a(e eVar, e0 e0Var) throws IOException {
            f fVar = this.f5039a;
            if (fVar != null) {
                fVar.a(eVar, e0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDHttpClient.java */
    /* loaded from: classes.dex */
    public class c implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f5041a;

        c(f fVar) {
            this.f5041a = fVar;
        }

        /* renamed from: ًًٌٍٍَِّّْْٖٕٖٖٕٖٕٕٙٗٛٝٓٓ٘ٔٙ٘ٔٝ٘ٙٝٝ٘ٙٔٛٚ  reason: not valid java name and contains not printable characters */
        private static String m4135(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17070));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28634));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8259));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَُُُِِِّّْْْْْٟٜٕٟٟٕٟٞٓٙٗٙٛٚ٘ٔٚٞٞٝ٘  reason: not valid java name and contains not printable characters */
        private static int m4136(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-960971826);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // g.f
        public void a(e eVar, IOException iOException) {
            f fVar = this.f5041a;
            if (fVar != null) {
                fVar.a(eVar, iOException);
            }
        }

        @Override // g.f
        public void a(e eVar, e0 e0Var) throws IOException {
            f fVar = this.f5041a;
            if (fVar != null) {
                fVar.a(eVar, e0Var);
            }
        }
    }

    /* compiled from: DDHttpClient.java */
    /* loaded from: classes.dex */
    class d implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f5043a;

        d(f fVar) {
            this.f5043a = fVar;
        }

        /* renamed from: ًًًٌٌٍَُِِِّّّْْْْٟٜٕٜٕٟٖٖٞٝٔٓٔٚٝٝٞٗٚٓٝٝ  reason: not valid java name and contains not printable characters */
        private static int m4137(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-127954906);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُِِِِّّْْْٜٜٖٖٟٖٟٟٕٖٕٓٚٛٚٙ٘ٗٞٛ٘ٓٛٞ  reason: not valid java name and contains not printable characters */
        private static String m4138(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28114));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24131));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50591));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // g.f
        public void a(e eVar, IOException iOException) {
            f fVar = this.f5043a;
            if (fVar != null) {
                fVar.a(eVar, iOException);
            }
        }

        @Override // g.f
        public void a(e eVar, e0 e0Var) throws IOException {
            f fVar = this.f5043a;
            if (fVar != null) {
                fVar.a(eVar, e0Var);
            }
        }
    }

    public static a a() {
        if (f5035b == null) {
            f5035b = new a();
        }
        return f5035b;
    }

    public void a(String str, f fVar) {
        this.f5036a.a(new c0.a().b(str).a()).a(new C0115a(fVar));
    }

    public void a(String str, s.a aVar, f fVar) {
        this.f5036a.a(new c0.a().b(str).c(aVar.a()).a()).a(new b(fVar));
    }

    private int a(long j2) {
        return (((int) (((j2 / 1024) / 1024) / 100)) * 10) + 10;
    }

    private x a(String str) {
        int lastIndexOf;
        x b2 = x.b(m4130("댩뼡쳼ﾓ댡뼲쳭ﾋ댡뼾쳢\uffd0댧뼲쳸ﾚ댼뽼쳿ﾋ댺뼴쳭ﾒ").intern());
        if (!k0.e(str) && (lastIndexOf = str.lastIndexOf(m4130("덦").intern())) >= 0 && lastIndexOf < str.length()) {
            String substring = str.substring(lastIndexOf);
            String str2 = null;
            char c2 = 65535;
            switch (substring.hashCode()) {
                case 1422640:
                    if (substring.equals(m4130("덦뽢쳫ￍ").intern())) {
                        c2 = '\r';
                        break;
                    }
                    break;
                case 1422687:
                    if (substring.equals(m4130("덦뽢쳫ﾞ").intern())) {
                        c2 = '\f';
                        break;
                    }
                    break;
                case 1422702:
                    if (substring.equals(m4130("덦뽢쳫ﾏ").intern())) {
                        c2 = '\n';
                        break;
                    }
                    break;
                case 1466709:
                    if (substring.equals(m4130("덦뼰쳭ﾜ").intern())) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1467270:
                    if (substring.equals(m4130("덦뼰쳿ﾙ").intern())) {
                        c2 = 14;
                        break;
                    }
                    break;
                case 1467366:
                    if (substring.equals(m4130("덦뼰쳺ﾖ").intern())) {
                        c2 = 15;
                        break;
                    }
                    break;
                case 1467441:
                    if (substring.equals(m4130("덦뼰쳴ﾉ").intern())) {
                        c2 = 16;
                        break;
                    }
                    break;
                case 1471855:
                    if (substring.equals(m4130("덦뼷쳠ﾜ").intern())) {
                        c2 = 17;
                        break;
                    }
                    break;
                case 1471861:
                    if (substring.equals(m4130("덦뼷쳠ﾖ").intern())) {
                        c2 = 18;
                        break;
                    }
                    break;
                case 1471874:
                    if (substring.equals(m4130("덦뼷쳠ﾉ").intern())) {
                        c2 = 19;
                        break;
                    }
                    break;
                case 1472726:
                    if (substring.equals(m4130("덦뼶쳥ﾙ").intern())) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 1475827:
                    if (substring.equals(m4130("덦뼻쳼ﾘ").intern())) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1476865:
                    if (substring.equals(m4130("덦뼼첸ﾉ").intern())) {
                        c2 = 20;
                        break;
                    }
                    break;
                case 1478658:
                    if (substring.equals(m4130("덦뼼쳼ￌ").intern())) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1478659:
                    if (substring.equals(m4130("덦뼼쳼ￋ").intern())) {
                        c2 = 21;
                        break;
                    }
                    break;
                case 1478708:
                    if (substring.equals(m4130("덦뼼쳼ﾚ").intern())) {
                        c2 = 22;
                        break;
                    }
                    break;
                case 1478710:
                    if (substring.equals(m4130("덦뼼쳼ﾘ").intern())) {
                        c2 = 24;
                        break;
                    }
                    break;
                case 1478719:
                    if (substring.equals(m4130("덦뼼쳼ﾏ").intern())) {
                        c2 = '\t';
                        break;
                    }
                    break;
                case 1480347:
                    if (substring.equals(m4130("덦뼾쳫ﾞ").intern())) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1480353:
                    if (substring.equals(m4130("덦뼾쳫ﾘ").intern())) {
                        c2 = 25;
                        break;
                    }
                    break;
                case 1480359:
                    if (substring.equals(m4130("덦뼾쳫ﾒ").intern())) {
                        c2 = 26;
                        break;
                    }
                    break;
                case 1480368:
                    if (substring.equals(m4130("덦뼾쳫ﾉ").intern())) {
                        c2 = 27;
                        break;
                    }
                    break;
                case 1481220:
                    if (substring.equals(m4130("덦뼡쳨ﾙ").intern())) {
                        c2 = 29;
                        break;
                    }
                    break;
                case 1481531:
                    if (substring.equals(m4130("덦뼡쳢ﾘ").intern())) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1485698:
                    if (substring.equals(m4130("덦뼥쳴ﾋ").intern())) {
                        c2 = 28;
                        break;
                    }
                    break;
                case 44103874:
                    if (substring.equals(m4130("덦뽢쳫ﾏ댸").intern())) {
                        c2 = 11;
                        break;
                    }
                    break;
                case 45627542:
                    if (substring.equals(m4130("덦뼷쳠ﾞ댫").intern())) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 45750678:
                    if (substring.equals(m4130("덦뼻쳼ﾚ댯").intern())) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 45840051:
                    if (substring.equals(m4130("덦뼼쳼ﾚ댯").intern())) {
                        c2 = 23;
                        break;
                    }
                    break;
                case 45840107:
                    if (substring.equals(m4130("덦뼼쳼ﾘ댩").intern())) {
                        c2 = 7;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    str2 = m4130("댡뼼쳭ﾘ댭뽾쳫ﾖ댮").intern();
                    break;
                case 1:
                    str2 = m4130("댡뼼쳭ﾘ댭뽾쳦ﾏ댭뼶").intern();
                    break;
                case 2:
                    str2 = m4130("댩뼡쳼ﾓ댡뼲쳭ﾋ댡뼾쳢\uffd0댰뽼쳦ﾏ댯").intern();
                    break;
                case 3:
                    str2 = m4130("댡뼼쳭ﾘ댭뽾쳼ﾑ댯").intern();
                    break;
                case 4:
                    str2 = m4130("댩뼤쳨ﾖ댧뽾쳡ﾏ덼").intern();
                    break;
                case 5:
                    str2 = m4130("댩뼤쳨ﾖ댧뽾쳴ￒ댮뼽쳭ﾜ").intern();
                    break;
                case 6:
                case 7:
                    str2 = m4130("댩뼤쳨ﾖ댧뽾쳡ﾏ댭뼶").intern();
                    break;
                case '\b':
                    str2 = m4130("댩뼤쳨ﾖ댧뽾쳣ﾘ댯").intern();
                    break;
                case '\t':
                    str2 = m4130("댩뼤쳨ﾖ댧뽾쳴ￒ댥뼤쳿ﾚ댸뼰쳯ﾔ").intern();
                    break;
                case '\n':
                case 11:
                case '\f':
                case '\r':
                    str2 = m4130("댾뼸쳨ﾚ댧뽾첿ﾘ댸뼡").intern();
                    break;
                case 14:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댥뼢첡ﾞ댻뼷").intern();
                    break;
                case 15:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댥뼢쳺ﾖ댬뼴쳣").intern();
                    break;
                case 16:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳭ﾑ댦뼾쳨ﾚ댰").intern();
                    break;
                case 17:
                case 18:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댮뼽쳥ﾜ").intern();
                    break;
                case 19:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댮뼽쳺").intern();
                    break;
                case 20:
                case 21:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳡ﾏ덼").intern();
                    break;
                case 22:
                case 23:
                case 24:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳡ﾏ댭뼶").intern();
                    break;
                case 25:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댼뼹쳩ﾐ댺뼰첧ﾐ댯뼶").intern();
                    break;
                case 26:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳴ￒ댧뼶쳡ￔ댧뼶쳫").intern();
                    break;
                case 27:
                    str2 = m4130("댾뼸쳨ﾚ댧뽾쳣ﾘ댯").intern();
                    break;
                case 28:
                    str2 = m4130("댼뼴쳴ﾋ덧뼡쳠ﾞ댡뼿").intern();
                    break;
                case 29:
                    str2 = m4130("댩뼡쳼ﾓ댡뼲쳭ﾋ댡뼾쳢\uffd0댸뼵쳪").intern();
                    break;
            }
            if (str2 != null) {
                return x.b(str2);
            }
        }
        return b2;
    }

    public void a(String str, Map<String, String> map, Map<String, File> map2, f fVar, i iVar) {
        y.a a2 = new y.a().a(y.FORM);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a2.a(entry.getKey(), entry.getValue());
        }
        long j2 = 0;
        for (Map.Entry<String, File> entry2 : map2.entrySet()) {
            File value = entry2.getValue();
            a2.a(entry2.getKey(), value.getName(), d0.a(a(value.getName()), value));
            j2 += value.length();
        }
        a(a(j2)).a(new c0.a().b(str).c(h.a(a2.a(), iVar)).a()).a(new c(fVar));
    }

    public void a(String str, Map<String, String> map, String str2, File file, f fVar) {
        d0 a2 = d0.a(x.b(m4130("댩뼡쳼ﾓ댡뼲쳭ﾋ댡뼾쳢\uffd0댧뼲쳸ﾚ댼뽼쳿ﾋ댺뼴쳭ﾒ").intern()), file);
        y.a a3 = new y.a().a(y.FORM);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a3.a(entry.getKey(), entry.getValue());
        }
        this.f5036a.a(new c0.a().b(str).c(a3.a(str2, file.getName(), a2).a()).a()).a(new d(fVar));
    }
}
