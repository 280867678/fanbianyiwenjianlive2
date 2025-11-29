package com.mixpanel.android.viewcrawler;

import com.mixpanel.android.java_websocket.drafts.C8307a;
import com.mixpanel.android.java_websocket.exceptions.NotSendableException;
import com.mixpanel.android.java_websocket.exceptions.WebsocketNotConnectedException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p273a.AbstractRunnableC8287b;
import com.mixpanel.android.java_websocket.p274b.AbstractC8298h;
import com.mixpanel.android.util.C8435f;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class EditorConnection {

    /* renamed from: d */
    private static final int f27267d = 5000;

    /* renamed from: e */
    private static final ByteBuffer f27268e = ByteBuffer.allocate(0);

    /* renamed from: f */
    private static final String f27269f = "MixpanelAPI.EditorCnctn";

    /* renamed from: a */
    private final AbstractC8444a f27270a;

    /* renamed from: b */
    private final C8445b f27271b;

    /* renamed from: c */
    private final URI f27272c;

    /* renamed from: com.mixpanel.android.viewcrawler.EditorConnection$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8444a {
        /* renamed from: a */
        void mo42303a();

        /* renamed from: a */
        void mo42302a(JSONObject jSONObject);

        /* renamed from: b */
        void mo42301b();

        /* renamed from: b */
        void mo42300b(JSONObject jSONObject);

        /* renamed from: c */
        void mo42299c(JSONObject jSONObject);

        /* renamed from: d */
        void mo42298d(JSONObject jSONObject);

        /* renamed from: e */
        void mo42297e(JSONObject jSONObject);
    }

    /* loaded from: classes3.dex */
    public class EditorConnectionException extends IOException {
        private static final long serialVersionUID = -1884953175346045636L;

        public EditorConnectionException(Throwable th) {
            super(th.getMessage());
        }
    }

    public EditorConnection(URI uri, AbstractC8444a aVar, Socket socket) throws EditorConnectionException {
        this.f27270a = aVar;
        this.f27272c = uri;
        try {
            this.f27271b = new C8445b(uri, 5000, socket);
            this.f27271b.m43246o();
        } catch (InterruptedException e) {
            throw new EditorConnectionException(e);
        }
    }

    /* renamed from: a */
    public boolean m42367a() {
        return !this.f27271b.mo43119i() && !this.f27271b.mo43121g() && !this.f27271b.mo43120h();
    }

    /* renamed from: b */
    public boolean m42365b() {
        return this.f27271b.mo43123f();
    }

    /* renamed from: c */
    public BufferedOutputStream m42363c() {
        return new BufferedOutputStream(new C8446c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.viewcrawler.EditorConnection$b */
    /* loaded from: classes3.dex */
    public class C8445b extends AbstractRunnableC8287b {
        public C8445b(URI uri, int i, Socket socket) throws InterruptedException {
            super(uri, new C8307a(), null, i);
            m43253a(socket);
        }

        @Override // com.mixpanel.android.java_websocket.p273a.AbstractRunnableC8287b
        /* renamed from: a */
        public void mo42360a(AbstractC8298h hVar) {
            C8435f.m42394a(EditorConnection.f27269f, "Websocket connected");
        }

        @Override // com.mixpanel.android.java_websocket.p273a.AbstractRunnableC8287b
        /* renamed from: b */
        public void mo42357b(String str) {
            C8435f.m42394a(EditorConnection.f27269f, "Received message from editor:\n" + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("type");
                if (string.equals("device_info_request")) {
                    EditorConnection.this.f27270a.mo42303a();
                } else if (string.equals("snapshot_request")) {
                    EditorConnection.this.f27270a.mo42302a(jSONObject);
                } else if (string.equals("change_request")) {
                    EditorConnection.this.f27270a.mo42300b(jSONObject);
                } else if (string.equals("event_binding_request")) {
                    EditorConnection.this.f27270a.mo42298d(jSONObject);
                } else if (string.equals("clear_request")) {
                    EditorConnection.this.f27270a.mo42299c(jSONObject);
                } else if (string.equals("tweak_request")) {
                    EditorConnection.this.f27270a.mo42297e(jSONObject);
                }
            } catch (JSONException e) {
                C8435f.m42384e(EditorConnection.f27269f, "Bad JSON received:" + str, e);
            }
        }

        @Override // com.mixpanel.android.java_websocket.p273a.AbstractRunnableC8287b
        /* renamed from: b */
        public void mo42358b(int i, String str, boolean z) {
            C8435f.m42394a(EditorConnection.f27269f, "WebSocket closed. Code: " + i + ", reason: " + str + "\nURI: " + EditorConnection.this.f27272c);
            EditorConnection.this.f27270a.mo42301b();
        }

        @Override // com.mixpanel.android.java_websocket.p273a.AbstractRunnableC8287b
        /* renamed from: a */
        public void mo42359a(Exception exc) {
            if (exc == null || exc.getMessage() == null) {
                C8435f.m42385e(EditorConnection.f27269f, "Unknown websocket error occurred");
                return;
            }
            C8435f.m42385e(EditorConnection.f27269f, "Websocket Error: " + exc.getMessage());
        }
    }

    /* renamed from: com.mixpanel.android.viewcrawler.EditorConnection$c */
    /* loaded from: classes3.dex */
    private class C8446c extends OutputStream {
        private C8446c() {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws EditorConnectionException {
            write(new byte[]{(byte) i}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws EditorConnectionException {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws EditorConnectionException {
            try {
                EditorConnection.this.f27271b.mo43141a(Framedata.Opcode.TEXT, ByteBuffer.wrap(bArr, i, i2), false);
            } catch (NotSendableException e) {
                throw new EditorConnectionException(e);
            } catch (WebsocketNotConnectedException e2) {
                throw new EditorConnectionException(e2);
            }
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EditorConnectionException {
            try {
                EditorConnection.this.f27271b.mo43141a(Framedata.Opcode.TEXT, EditorConnection.f27268e, true);
            } catch (NotSendableException e) {
                throw new EditorConnectionException(e);
            } catch (WebsocketNotConnectedException e2) {
                throw new EditorConnectionException(e2);
            }
        }
    }
}
