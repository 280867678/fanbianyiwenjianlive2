package com.android.p331dx.command.annotool;

import com.android.p331dx.command.annotool.Main;
import com.android.p331dx.p332cf.direct.ClassPathOpener;

/* renamed from: com.android.dx.command.annotool.AnnotationLister */
/* loaded from: classes.dex */
public class AnnotationLister {

    /* renamed from: com.android.dx.command.annotool.AnnotationLister$1 */
    /* loaded from: classes.dex */
    public class C27101 implements ClassPathOpener.Consumer {
    }

    /* renamed from: com.android.dx.command.annotool.AnnotationLister$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C27112 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9480a = new int[Main.PrintType.values().length];

        static {
            try {
                f9480a[Main.PrintType.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9480a[Main.PrintType.INNERCLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9480a[Main.PrintType.METHOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9480a[Main.PrintType.PACKAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
