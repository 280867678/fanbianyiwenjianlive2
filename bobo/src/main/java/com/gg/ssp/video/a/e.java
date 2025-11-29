package com.gg.ssp.video.a;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.gg.ssp.video.a.a.b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* access modifiers changed from: package-private */
/* compiled from: HttpProxyCache */
public class e extends t {
    public static final String a = "e";
    private final m d;
    private final b e;
    private b f;
    private boolean g = false;

    public e(m mVar, b bVar) {
        super(mVar, bVar);
        this.e = bVar;
        this.d = mVar;
    }

    public void a(b bVar) {
        this.f = bVar;
    }

    public void a(d dVar, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(b(dVar).getBytes("UTF-8"));
        long j = dVar.b;
        if (this.g || !a(dVar)) {
            Log.i(a, "processRequest: responseWithoutCache");
            a(true);
            b(bufferedOutputStream, j);
            return;
        }
        Log.i(a, "processRequest: responseWithCache");
        a(false);
        a(bufferedOutputStream, j);
    }

    public void a() {
        this.g = true;
    }

    private boolean a(d dVar) {
        boolean z = this.d.a() > 0;
        long a2 = this.e.a();
        long j = dVar.b;
        if (!z || !dVar.c || j <= a2 + 2097152) {
            return true;
        }
        return false;
    }

    private String b(d dVar) {
        String c = this.d.c();
        boolean z = !TextUtils.isEmpty(c);
        long a2 = this.e.d() ? this.e.a() : this.d.a();
        boolean z2 = a2 >= 0;
        long j = dVar.c ? a2 - dVar.b : a2;
        boolean z3 = z2 && dVar.c;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? a("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z3 ? a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.b), Long.valueOf(a2 - 1), Long.valueOf(a2)) : str);
        if (z) {
            str = a("Content-Type: %s\n", c);
        }
        sb.append(str);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        return sb.toString();
    }

    private void a(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                int a2 = a(bArr, j, bArr.length);
                if (a2 == -1 || this.c) {
                    outputStream.flush();
                } else {
                    outputStream.write(bArr, 0, a2);
                    j += (long) a2;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                outputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    outputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        }
        outputStream.flush();
        try {
            outputStream.close();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    private void b(OutputStream outputStream, long j) {
        IOException e2;
        m mVar = new m(this.d);
        try {
            mVar.a((long) ((int) j));
            byte[] bArr = new byte[8192];
            while (true) {
                int a2 = mVar.a(bArr);
                if (a2 == -1) {
                    break;
                }
                outputStream.write(bArr, 0, a2);
            }
            outputStream.flush();
            try {
                outputStream.close();
            } catch (IOException e3) {
                e2 = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            try {
                outputStream.close();
            } catch (IOException e5) {
                e2 = e5;
            }
        } catch (Throwable th) {
            try {
                outputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            mVar.b();
            throw th;
        }
        mVar.b();
        e2.printStackTrace();
        mVar.b();
    }

    private String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.video.a.t
    public void a(int i) {
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(this.e.a, this.d.d(), i);
        }
    }
}
