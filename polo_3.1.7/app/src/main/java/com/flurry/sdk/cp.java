package com.flurry.sdk;

import com.flurry.sdk.cc;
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

/* loaded from: classes.dex */
public abstract class cp implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public String f1810a;

    /* renamed from: b  reason: collision with root package name */
    public cc f1811b;

    /* renamed from: c  reason: collision with root package name */
    public String f1812c;

    /* renamed from: d  reason: collision with root package name */
    public String f1813d;

    /* renamed from: e  reason: collision with root package name */
    public String f1814e;

    /* renamed from: f  reason: collision with root package name */
    public String f1815f;

    /* renamed from: g  reason: collision with root package name */
    public String f1816g;

    /* renamed from: h  reason: collision with root package name */
    public String f1817h;

    public abstract InputStream a() throws IOException;

    public boolean a(String str) {
        return true;
    }

    public abstract void b();

    public boolean c() {
        return true;
    }

    public final String d() {
        return this.f1812c;
    }

    public final String e() {
        return this.f1813d;
    }

    public final String f() {
        return this.f1815f;
    }

    public final String g() {
        return this.f1816g;
    }

    public final cc h() {
        return this.f1811b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1811b = cc.f1767a;
        InputStream inputStream = null;
        try {
            try {
                try {
                    InputStream a2 = a();
                    if (this.f1811b != cc.f1767a) {
                        if (a2 != null) {
                            try {
                                a2.close();
                            } catch (IOException e2) {
                                cy.a(5, "Transport", e2.getMessage(), e2);
                            }
                        }
                        b();
                    } else if (a2 == null) {
                        cy.b("Transport", "Null InputStream");
                        this.f1811b = new cc(cc.a.IO, "Null InputStream");
                        if (a2 != null) {
                            try {
                                a2.close();
                            } catch (IOException e3) {
                                cy.a(5, "Transport", e3.getMessage(), e3);
                            }
                        }
                        b();
                    } else {
                        ReadableByteChannel newChannel = Channels.newChannel(a2);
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
                        if (!a(byteArrayOutputStream.toString())) {
                            this.f1811b = new cc(cc.a.AUTHENTICATE, "Signature Error.");
                            if (a2 != null) {
                                try {
                                    a2.close();
                                } catch (IOException e4) {
                                    cy.a(5, "Transport", e4.getMessage(), e4);
                                }
                            }
                            b();
                            return;
                        }
                        this.f1817h = new String(byteArrayOutputStream.toByteArray(), EncryptUtil.CHARSET);
                        if (a2 != null) {
                            try {
                                a2.close();
                            } catch (IOException e5) {
                                cy.a(5, "Transport", e5.getMessage(), e5);
                            }
                        }
                        b();
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e6) {
                            cy.a(5, "Transport", e6.getMessage(), e6);
                        }
                    }
                    b();
                    throw th;
                }
            } catch (MalformedURLException e7) {
                this.f1811b = new cc(cc.a.OTHER, e7.toString());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        cy.a(5, "Transport", e8.getMessage(), e8);
                    }
                }
                b();
            } catch (SSLException e9) {
                cy.a("Transport", e9.getMessage(), e9);
                this.f1811b = new cc(cc.a.UNKNOWN_CERTIFICATE, e9.toString());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e10) {
                        cy.a(5, "Transport", e10.getMessage(), e10);
                    }
                }
                b();
            }
        } catch (IOException e11) {
            cy.a("Transport", e11.getMessage(), e11);
            this.f1811b = new cc(cc.a.IO, e11.toString());
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e12) {
                    cy.a(5, "Transport", e12.getMessage(), e12);
                }
            }
            b();
        } catch (Exception e13) {
            this.f1811b = new cc(cc.a.OTHER, e13.toString());
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e14) {
                    cy.a(5, "Transport", e14.getMessage(), e14);
                }
            }
            b();
        }
    }
}
