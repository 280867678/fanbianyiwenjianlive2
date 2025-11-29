package com.android.p331dx.command.annotool;

import java.lang.annotation.ElementType;
import java.util.EnumSet;

/* renamed from: com.android.dx.command.annotool.Main */
/* loaded from: classes.dex */
public class Main {

    /* renamed from: com.android.dx.command.annotool.Main$Arguments */
    /* loaded from: classes.dex */
    static class Arguments {

        /* renamed from: a */
        public EnumSet<ElementType> f9481a = EnumSet.noneOf(ElementType.class);

        /* renamed from: b */
        public EnumSet<PrintType> f9482b = EnumSet.noneOf(PrintType.class);
    }

    /* renamed from: com.android.dx.command.annotool.Main$InvalidArgumentException */
    /* loaded from: classes.dex */
    private static class InvalidArgumentException extends Exception {
    }

    /* renamed from: com.android.dx.command.annotool.Main$PrintType */
    /* loaded from: classes.dex */
    enum PrintType {
        CLASS,
        INNERCLASS,
        METHOD,
        PACKAGE
    }
}
