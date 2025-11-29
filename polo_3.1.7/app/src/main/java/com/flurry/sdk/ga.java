package com.flurry.sdk;

import android.support.annotation.Nullable;
import com.flurry.sdk.be;
import com.flurry.sdk.ex;
import com.flurry.sdk.gd;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class ga extends f implements gd {

    /* renamed from: a  reason: collision with root package name */
    public static BufferedOutputStream f2117a;

    /* renamed from: d  reason: collision with root package name */
    public static int f2118d;

    /* renamed from: b  reason: collision with root package name */
    public gc f2119b;

    /* renamed from: e  reason: collision with root package name */
    public ReentrantLock f2120e = new ReentrantLock(true);

    public ga() {
        super("BufferedFrameAppender", ex.a(ex.a.CORE));
        this.f2119b = null;
        this.f2119b = new gc();
    }

    @Override // com.flurry.sdk.gd
    public final void b() {
        this.f2120e.lock();
        try {
            if (c()) {
                a();
            }
            js jsVar = new js(ff.c(), "currentFile");
            File file = new File(jsVar.f2296a, jsVar.f2297b);
            be.b a2 = gb.a(file);
            boolean z = false;
            if (a2 != be.b.SUCCEED) {
                be a3 = be.a();
                HashMap hashMap = new HashMap();
                hashMap.put("fl.length", String.valueOf(a2.f1622h));
                hashMap.put("fl.frame.count", String.valueOf(a2.f1623i));
                hashMap.put("fl.last.frame.type", String.valueOf((a2.j == null || a2.j.isEmpty()) ? jo.UNKNOWN : a2.j.get(a2.j.size() - 1)));
                hashMap.put("fl.failure.type", String.valueOf(a2));
                hashMap.put("fl.failure.reason", a2.f1621g);
                hashMap.put("fl.mandatory.frames", String.valueOf(a2.k));
                a2.f1621g = null;
                a2.f1622h = 0;
                a2.f1623i = 0;
                a2.j = null;
                a2.k = null;
                a3.f1611a++;
                be.a("Flurry.SDKReport.PayloadError", hashMap);
                cy.a(5, "BufferedFrameAppender", "File deleted status: " + file.delete() + " InProgress.");
            } else {
                js jsVar2 = new js(ff.b(), String.format(Locale.US, "completed-%d", Long.valueOf(System.currentTimeMillis())));
                if (fg.a(jsVar, jsVar2) && fg.a(jsVar.f2296a, jsVar.f2297b, jsVar2.f2296a, jsVar2.f2297b)) {
                    boolean a4 = jt.a(jsVar, jsVar2);
                    z = a4 ? jt.a(jsVar) : a4;
                }
                cy.a(4, "BufferedFrameAppender", "File moved status: " + z + " InProgress to Completed.");
            }
        } finally {
            this.f2120e.unlock();
        }
    }

    @Override // com.flurry.sdk.gd
    public final boolean c() {
        return f2117a != null;
    }

    @Override // com.flurry.sdk.gd
    public final void a(final jq jqVar, @Nullable final gd.a aVar) {
        cy.a(2, "BufferedFrameAppender", "Appending Frame:" + jqVar.a());
        runAsync(new eb() { // from class: com.flurry.sdk.ga.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                ga.this.f2120e.lock();
                try {
                    ga.a(ga.this, jqVar);
                    if (aVar != null) {
                        aVar.a();
                    }
                } finally {
                    ga.this.f2120e.unlock();
                }
            }
        });
    }

    @Override // com.flurry.sdk.gd
    public final void a(final jq jqVar) {
        cy.a(2, "BufferedFrameAppender", "Appending Frame:" + jqVar.a());
        runSync(new eb() { // from class: com.flurry.sdk.ga.2
            @Override // com.flurry.sdk.eb
            public final void a() {
                ga.this.f2120e.lock();
                try {
                    ga.a(ga.this, jqVar);
                } finally {
                    ga.this.f2120e.unlock();
                }
            }
        });
    }

    @Override // com.flurry.sdk.gd
    public final void a() {
        cy.a(2, "BufferedFrameAppender", "Close");
        this.f2120e.lock();
        try {
            f2118d = 0;
            dz.a(f2117a);
            f2117a = null;
        } finally {
            this.f2120e.unlock();
        }
    }

    @Override // com.flurry.sdk.gd
    public final boolean a(String str, String str2) {
        IOException e2;
        cy.a(2, "BufferedFrameAppender", "Open");
        this.f2120e.lock();
        boolean z = true;
        try {
            try {
                File file = new File(str, str2);
                if (!file.exists() && !dy.a(file)) {
                    throw new IOException("Frame file: Error creating directory for :" + file.getAbsolutePath());
                }
                f2117a = new BufferedOutputStream(new FileOutputStream(file, true));
                try {
                    f2118d = 0;
                } catch (IOException e3) {
                    e2 = e3;
                    cy.a(6, "BufferedFrameAppender", "Error in opening file:" + str2 + " Message:" + e2.getMessage());
                    return z;
                }
            } finally {
                this.f2120e.unlock();
            }
        } catch (IOException e4) {
            e2 = e4;
            z = false;
        }
        return z;
    }

    public static /* synthetic */ void a(ga gaVar, jq jqVar) {
        boolean z = true;
        f2118d++;
        byte[] a2 = gaVar.f2119b.a(jqVar);
        if (a2 != null) {
            try {
                f2117a.write(a2);
                f2117a.flush();
            } catch (IOException e2) {
                cy.a(2, "BufferedFrameAppender", "Error appending frame:" + e2.getMessage());
            }
            cy.a(2, "BufferedFrameAppender", "Appending Frame " + jqVar.a() + " frameSaved:" + z + " frameCount:" + f2118d);
        }
        z = false;
        cy.a(2, "BufferedFrameAppender", "Appending Frame " + jqVar.a() + " frameSaved:" + z + " frameCount:" + f2118d);
    }
}
