package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes5.dex */
public final class a70 {
    public final x40 OooO00o;
    public final y60 OooO0O0;
    public final c50 OooO0OO;
    public final o50 OooO0Oo;
    public int OooO0o;
    public List<Proxy> OooO0o0 = Collections.emptyList();
    public List<InetSocketAddress> OooO0oO = Collections.emptyList();
    public final List<d60> OooO0oo = new ArrayList();

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final List<d60> OooO00o;
        public int OooO0O0 = 0;

        public OooO00o(List<d60> list) {
            this.OooO00o = list;
        }

        public List<d60> OooO00o() {
            return new ArrayList(this.OooO00o);
        }

        public boolean OooO0O0() {
            return this.OooO0O0 < this.OooO00o.size();
        }

        public d60 OooO0OO() {
            if (OooO0O0()) {
                List<d60> list = this.OooO00o;
                int i = this.OooO0O0;
                this.OooO0O0 = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public a70(x40 x40Var, y60 y60Var, c50 c50Var, o50 o50Var) {
        this.OooO00o = x40Var;
        this.OooO0O0 = y60Var;
        this.OooO0OO = c50Var;
        this.OooO0Oo = o50Var;
        OooO0oO(x40Var.OooOO0o(), x40Var.OooO0oO());
    }

    public static String OooO00o(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    public boolean OooO0O0() {
        return OooO0OO() || !this.OooO0oo.isEmpty();
    }

    public final boolean OooO0OO() {
        return this.OooO0o < this.OooO0o0.size();
    }

    public OooO00o OooO0Oo() throws IOException {
        if (OooO0O0()) {
            ArrayList arrayList = new ArrayList();
            while (OooO0OO()) {
                Proxy OooO0o0 = OooO0o0();
                int size = this.OooO0oO.size();
                for (int i = 0; i < size; i++) {
                    d60 d60Var = new d60(this.OooO00o, OooO0o0, this.OooO0oO.get(i));
                    if (this.OooO0O0.OooO0OO(d60Var)) {
                        this.OooO0oo.add(d60Var);
                    } else {
                        arrayList.add(d60Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.OooO0oo);
                this.OooO0oo.clear();
            }
            return new OooO00o(arrayList);
        }
        throw new NoSuchElementException();
    }

    public final void OooO0o(Proxy proxy) throws IOException {
        String str;
        int i;
        this.OooO0oO = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.OooO00o.OooOO0o().OooOOO0();
            i = this.OooO00o.OooOO0o().OooOoO0();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = OooO00o(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.OooO0oO.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.OooO0Oo.OooOO0(this.OooO0OO, str);
            List<InetAddress> OooO00o2 = this.OooO00o.OooO0OO().OooO00o(str);
            if (!OooO00o2.isEmpty()) {
                this.OooO0Oo.OooO(this.OooO0OO, str, OooO00o2);
                int size = OooO00o2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.OooO0oO.add(new InetSocketAddress(OooO00o2.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.OooO00o.OooO0OO() + " returned no addresses for " + str);
        }
    }

    public final Proxy OooO0o0() throws IOException {
        if (OooO0OO()) {
            List<Proxy> list = this.OooO0o0;
            int i = this.OooO0o;
            this.OooO0o = i + 1;
            Proxy proxy = list.get(i);
            OooO0o(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.OooO00o.OooOO0o().OooOOO0() + "; exhausted proxy configurations: " + this.OooO0o0);
    }

    public final void OooO0oO(s50 s50Var, Proxy proxy) {
        if (proxy != null) {
            this.OooO0o0 = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.OooO00o.OooO().select(s50Var.OooOooo());
            this.OooO0o0 = (select == null || select.isEmpty()) ? j60.OooOo00(Proxy.NO_PROXY) : j60.OooOOoo(select);
        }
        this.OooO0o = 0;
    }
}
