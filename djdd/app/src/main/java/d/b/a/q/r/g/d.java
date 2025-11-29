package d.b.a.q.r.g;

import a.b.a.g0;
import android.util.Log;
import d.b.a.q.c;
import d.b.a.q.k;
import d.b.a.q.m;
import d.b.a.q.p.u;
import d.b.a.w.a;
import java.io.File;
import java.io.IOException;

/* compiled from: GifDrawableEncoder.java */
/* loaded from: classes.dex */
public class d implements m<c> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7051a = "GifEncoder";

    @Override // d.b.a.q.m
    @g0
    public c a(@g0 k kVar) {
        return c.SOURCE;
    }

    public boolean a(@g0 u<c> uVar, @g0 File file, @g0 k kVar) {
        try {
            a.a(uVar.get().c(), file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable(f7051a, 5)) {
                Log.w(f7051a, "Failed to encode GIF drawable data", e2);
            }
            return false;
        }
    }
}
