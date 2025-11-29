package com.mixpanel.android.java_websocket.drafts;

import android.annotation.SuppressLint;
import com.mixpanel.android.java_websocket.WebSocket;
import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.IncompleteHandshakeException;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.framing.C8313b;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8293c;
import com.mixpanel.android.java_websocket.p274b.AbstractC8296f;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.java_websocket.p274b.AbstractC8299i;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

@SuppressLint({"UseValueOf"})
/* renamed from: com.mixpanel.android.java_websocket.drafts.c */
/* loaded from: classes3.dex */
public class C8309c extends C8308b {

    /* renamed from: n */
    private static final byte[] f26651n = {-1, 0};

    /* renamed from: m */
    private boolean f26652m = false;

    /* renamed from: o */
    private final SecureRandom f26653o = new SecureRandom();

    /* renamed from: a */
    public static byte[] m43155a(String str, String str2, byte[] bArr) throws InvalidHandshakeException {
        byte[] a = m43156a(str);
        byte[] a2 = m43156a(str2);
        try {
            return MessageDigest.getInstance("MD5").digest(new byte[]{a[0], a[1], a[2], a[3], a2[0], a2[1], a2[2], a2[3], bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5], bArr[6], bArr[7]});
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: f */
    private static String m43150f() {
        SecureRandom secureRandom = new SecureRandom();
        long nextInt = secureRandom.nextInt(12) + 1;
        String l = Long.toString((secureRandom.nextInt(Math.abs(new Long(4294967295L / nextInt).intValue())) + 1) * nextInt);
        int nextInt2 = secureRandom.nextInt(12) + 1;
        String str = l;
        for (int i = 0; i < nextInt2; i++) {
            int abs = Math.abs(secureRandom.nextInt(str.length()));
            char nextInt3 = (char) (secureRandom.nextInt(95) + 33);
            if (nextInt3 >= '0' && nextInt3 <= '9') {
                nextInt3 = (char) (nextInt3 - 15);
            }
            str = new StringBuilder(str).insert(abs, nextInt3).toString();
        }
        for (int i2 = 0; i2 < nextInt; i2++) {
            str = new StringBuilder(str).insert(Math.abs(secureRandom.nextInt(str.length() - 1) + 1), ConstantUtils.PLACEHOLDER_STR_ONE).toString();
        }
        return str;
    }

    /* renamed from: a */
    private static byte[] m43156a(String str) throws InvalidHandshakeException {
        try {
            long parseLong = Long.parseLong(str.replaceAll("[^0-9]", ""));
            long length = str.split(ConstantUtils.PLACEHOLDER_STR_ONE).length - 1;
            if (length != 0) {
                long longValue = new Long(parseLong / length).longValue();
                return new byte[]{(byte) (longValue >> 24), (byte) ((longValue << 8) >> 24), (byte) ((longValue << 16) >> 24), (byte) ((longValue << 24) >> 24)};
            }
            throw new InvalidHandshakeException("invalid Sec-WebSocket-Key (/key2/)");
        } catch (NumberFormatException unused) {
            throw new InvalidHandshakeException("invalid Sec-WebSocket-Key (/key1/ or /key2/)");
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43160a(AbstractC8291a aVar, AbstractC8298h hVar) {
        if (this.f26652m) {
            return Draft.HandshakeState.NOT_MATCHED;
        }
        try {
            if (hVar.mo43234b("Sec-WebSocket-Origin").equals(aVar.mo43234b("Origin")) && m43181a(hVar)) {
                byte[] d = hVar.mo43231d();
                if (d == null || d.length == 0) {
                    throw new IncompleteHandshakeException();
                } else if (Arrays.equals(d, m43155a(aVar.mo43234b("Sec-WebSocket-Key1"), aVar.mo43234b("Sec-WebSocket-Key2"), aVar.mo43231d()))) {
                    return Draft.HandshakeState.MATCHED;
                } else {
                    return Draft.HandshakeState.NOT_MATCHED;
                }
            }
            return Draft.HandshakeState.NOT_MATCHED;
        } catch (InvalidHandshakeException e) {
            throw new RuntimeException("bad handshakerequest", e);
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43161a(AbstractC8291a aVar) {
        if (!aVar.mo43234b("Upgrade").equals("WebSocket") || !aVar.mo43234b("Connection").contains("Upgrade") || aVar.mo43234b("Sec-WebSocket-Key1").length() <= 0 || aVar.mo43234b("Sec-WebSocket-Key2").isEmpty() || !aVar.mo43232c("Origin")) {
            return Draft.HandshakeState.NOT_MATCHED;
        }
        return Draft.HandshakeState.MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8292b mo43158a(AbstractC8292b bVar) {
        bVar.mo43236a("Upgrade", "WebSocket");
        bVar.mo43236a("Connection", "Upgrade");
        bVar.mo43236a("Sec-WebSocket-Key1", m43150f());
        bVar.mo43236a("Sec-WebSocket-Key2", m43150f());
        if (!bVar.mo43232c("Origin")) {
            bVar.mo43236a("Origin", "random" + this.f26653o.nextInt());
        }
        byte[] bArr = new byte[8];
        this.f26653o.nextBytes(bArr);
        bVar.mo43235a(bArr);
        return bVar;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8293c mo43159a(AbstractC8291a aVar, AbstractC8299i iVar) throws InvalidHandshakeException {
        iVar.mo43228a("WebSocket Protocol Handshake");
        iVar.mo43236a("Upgrade", "WebSocket");
        iVar.mo43236a("Connection", aVar.mo43234b("Connection"));
        iVar.mo43236a("Sec-WebSocket-Origin", aVar.mo43234b("Origin"));
        iVar.mo43236a("Sec-WebSocket-Location", "ws://" + aVar.mo43234b("Host") + aVar.mo43238a());
        String b = aVar.mo43234b("Sec-WebSocket-Key1");
        String b2 = aVar.mo43234b("Sec-WebSocket-Key2");
        byte[] d = aVar.mo43231d();
        if (b == null || b2 == null || d == null || d.length != 8) {
            throw new InvalidHandshakeException("Bad keys");
        }
        iVar.mo43235a(m43155a(b, b2, d));
        return iVar;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: d */
    public AbstractC8296f mo43151d(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        AbstractC8293c a = m43176a(byteBuffer, this.f26635d);
        if ((a.mo43232c("Sec-WebSocket-Key1") || this.f26635d == WebSocket.Role.CLIENT) && !a.mo43232c("Sec-WebSocket-Version")) {
            byte[] bArr = new byte[this.f26635d == WebSocket.Role.SERVER ? 8 : 16];
            try {
                byteBuffer.get(bArr);
                a.mo43235a(bArr);
            } catch (BufferUnderflowException unused) {
                throw new IncompleteHandshakeException(byteBuffer.capacity() + 16);
            }
        }
        return a;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public List<Framedata> mo43152c(ByteBuffer byteBuffer) throws InvalidDataException {
        byteBuffer.mark();
        List<Framedata> e = super.m43163e(byteBuffer);
        if (e != null) {
            return e;
        }
        byteBuffer.reset();
        List<Framedata> list = this.f26648k;
        this.f26647j = true;
        if (this.f26649l == null) {
            this.f26649l = ByteBuffer.allocate(2);
            if (byteBuffer.remaining() <= this.f26649l.remaining()) {
                this.f26649l.put(byteBuffer);
                if (this.f26649l.hasRemaining()) {
                    this.f26648k = new LinkedList();
                    return list;
                } else if (Arrays.equals(this.f26649l.array(), f26651n)) {
                    list.add(new C8313b(1000));
                    return list;
                } else {
                    throw new InvalidFrameException();
                }
            } else {
                throw new InvalidFrameException();
            }
        } else {
            throw new InvalidFrameException();
        }
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public ByteBuffer mo43157a(Framedata framedata) {
        if (framedata.mo43083f() == Framedata.Opcode.CLOSING) {
            return ByteBuffer.wrap(f26651n);
        }
        return super.mo43157a(framedata);
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: b */
    public Draft.CloseHandshakeType mo43154b() {
        return Draft.CloseHandshakeType.ONEWAY;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.C8308b, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public Draft mo43153c() {
        return new C8309c();
    }
}
