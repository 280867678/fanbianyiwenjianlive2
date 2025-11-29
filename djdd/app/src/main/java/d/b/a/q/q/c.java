package d.b.a.q.q;

import a.b.a.g0;
import android.util.Log;
import d.b.a.q.d;
import d.b.a.q.k;
import d.b.a.w.a;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferEncoder.java */
/* loaded from: classes.dex */
public class c implements d<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6824a = "ByteBufferEncoder";

    public boolean a(@g0 ByteBuffer byteBuffer, @g0 File file, @g0 k kVar) {
        try {
            a.a(byteBuffer, file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable(f6824a, 3)) {
                Log.d(f6824a, "Failed to write data", e2);
            }
            return false;
        }
    }
}
