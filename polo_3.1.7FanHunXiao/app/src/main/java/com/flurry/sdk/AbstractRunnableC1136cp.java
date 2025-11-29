package com.flurry.sdk;

import com.flurry.sdk.C1120cc;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import javax.net.ssl.SSLException;

/* renamed from: com.flurry.sdk.cp */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1136cp implements Runnable {

    /* renamed from: a */
    public String f2592a;

    /* renamed from: b */
    public C1120cc f2593b;

    /* renamed from: c */
    public String f2594c;

    /* renamed from: d */
    public String f2595d;

    /* renamed from: e */
    public String f2596e;

    /* renamed from: f */
    public String f2597f;

    /* renamed from: g */
    public String f2598g;

    /* renamed from: h */
    public String f2599h;

    /* renamed from: a */
    public abstract InputStream mo19644a() throws IOException;

    /* renamed from: a */
    public boolean mo19643a(String str) {
        return true;
    }

    /* renamed from: b */
    public abstract void mo19642b();

    /* renamed from: c */
    public boolean mo19641c() {
        return true;
    }

    /* renamed from: d */
    public final String m19640d() {
        return this.f2594c;
    }

    /* renamed from: e */
    public final String m19639e() {
        return this.f2595d;
    }

    /* renamed from: f */
    public final String m19638f() {
        return this.f2597f;
    }

    /* renamed from: g */
    public final String m19637g() {
        return this.f2598g;
    }

    /* renamed from: h */
    public final C1120cc m19636h() {
        return this.f2593b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2593b = C1120cc.f2546a;
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream a = mo19644a();
                    if (this.f2593b != C1120cc.f2546a) {
                        if (a != null) {
                            try {
                                a.close();
                            } catch (IOException e) {
                                C1150cy.m19608a(5, "Transport", e.getMessage(), e);
                            }
                        }
                        mo19642b();
                    } else if (a == null) {
                        C1150cy.m19601b("Transport", "Null InputStream");
                        this.f2593b = new C1120cc(C1120cc.EnumC1121a.IO, "Null InputStream");
                        if (a != null) {
                            try {
                                a.close();
                            } catch (IOException e2) {
                                C1150cy.m19608a(5, "Transport", e2.getMessage(), e2);
                            }
                        }
                        mo19642b();
                    } else {
                        ReadableByteChannel newChannel = Channels.newChannel(a);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        WritableByteChannel newChannel2 = Channels.newChannel(byteArrayOutputStream);
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(16384);
                        while (true) {
                            if (newChannel.read(allocateDirect) < 0 && allocateDirect.position() <= 0) {
                                break;
                            }
                            allocateDirect.flip();
                            newChannel2.write(allocateDirect);
                            allocateDirect.compact();
                        }
                        byteArrayOutputStream.flush();
                        if (!mo19643a(byteArrayOutputStream.toString())) {
                            this.f2593b = new C1120cc(C1120cc.EnumC1121a.AUTHENTICATE, "Signature Error.");
                            if (a != null) {
                                try {
                                    a.close();
                                } catch (IOException e3) {
                                    C1150cy.m19608a(5, "Transport", e3.getMessage(), e3);
                                }
                            }
                            mo19642b();
                            return;
                        }
                        this.f2599h = new String(byteArrayOutputStream.toByteArray(), EncryptUtil.CHARSET);
                        if (a != null) {
                            try {
                                a.close();
                            } catch (IOException e4) {
                                C1150cy.m19608a(5, "Transport", e4.getMessage(), e4);
                            }
                        }
                        mo19642b();
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            C1150cy.m19608a(5, "Transport", e5.getMessage(), e5);
                        }
                    }
                    mo19642b();
                    throw th;
                }
            } catch (MalformedURLException e6) {
                this.f2593b = new C1120cc(C1120cc.EnumC1121a.OTHER, e6.toString());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e7) {
                        C1150cy.m19608a(5, "Transport", e7.getMessage(), e7);
                    }
                }
                mo19642b();
            } catch (SSLException e8) {
                C1150cy.m19606a("Transport", e8.getMessage(), e8);
                this.f2593b = new C1120cc(C1120cc.EnumC1121a.UNKNOWN_CERTIFICATE, e8.toString());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        C1150cy.m19608a(5, "Transport", e9.getMessage(), e9);
                    }
                }
                mo19642b();
            }
        } catch (IOException e10) {
            C1150cy.m19606a("Transport", e10.getMessage(), e10);
            this.f2593b = new C1120cc(C1120cc.EnumC1121a.IO, e10.toString());
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e11) {
                    C1150cy.m19608a(5, "Transport", e11.getMessage(), e11);
                }
            }
            mo19642b();
        } catch (Exception e12) {
            this.f2593b = new C1120cc(C1120cc.EnumC1121a.OTHER, e12.toString());
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e13) {
                    C1150cy.m19608a(5, "Transport", e13.getMessage(), e13);
                }
            }
            mo19642b();
        }
    }
}
