package com.android.p331dx.command.dexer;

import com.android.p331dx.dex.p333cf.CodeStatistics;
import com.android.p331dx.dex.p333cf.OptimizerOptions;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

/* renamed from: com.android.dx.command.dexer.DxContext */
/* loaded from: classes.dex */
public class DxContext {

    /* renamed from: a */
    public final CodeStatistics f9488a;

    /* renamed from: b */
    public final OptimizerOptions f9489b;

    /* renamed from: c */
    public final PrintStream f9490c;

    /* renamed from: d */
    public final PrintStream f9491d;

    /* renamed from: e */
    public final PrintStream f9492e;

    public DxContext(OutputStream outputStream, OutputStream outputStream2) {
        this.f9488a = new CodeStatistics();
        this.f9489b = new OptimizerOptions();
        this.f9492e = new PrintStream(new OutputStream() { // from class: com.android.dx.command.dexer.DxContext.1
            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
            }
        });
        this.f9490c = new PrintStream(outputStream);
        this.f9491d = new PrintStream(outputStream2);
    }

    public DxContext() {
        this(System.out, System.err);
    }
}
