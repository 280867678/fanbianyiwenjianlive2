package org.eclipse.jetty.server.p565c;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.nio.channels.Channel;
import java.nio.channels.ServerSocketChannel;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.c.c */
/* loaded from: classes.dex */
public class C20689c extends C20692f {

    /* renamed from: f */
    private static final AbstractC20904e f64302f = C20902d.m3444a(C20689c.class);

    @Override // org.eclipse.jetty.server.p565c.C20692f, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
        synchronized (this) {
            try {
                Channel inheritedChannel = System.inheritedChannel();
                if (inheritedChannel instanceof ServerSocketChannel) {
                    this.f64308s_ = (ServerSocketChannel) inheritedChannel;
                } else {
                    AbstractC20904e eVar = f64302f;
                    eVar.mo3414a("Unable to use System.inheritedChannel() [" + inheritedChannel + "]. Trying a new ServerSocketChannel at " + mo4606c() + C16737c.f52579I + mo4604d(), new Object[0]);
                }
                if (this.f64308s_ != null) {
                    this.f64308s_.configureBlocking(true);
                }
            } catch (NoSuchMethodError unused) {
                f64302f.mo3414a("Need at least Java 5 to use socket inherited from xinetd/inetd.", new Object[0]);
            }
            if (this.f64308s_ == null) {
                super.mo4239Z_();
            }
        }
    }
}
