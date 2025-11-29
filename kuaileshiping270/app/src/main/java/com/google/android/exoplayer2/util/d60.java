package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.CssParser;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class d60 {
    public final x40 OooO00o;
    public final Proxy OooO0O0;
    public final InetSocketAddress OooO0OO;

    public d60(x40 x40Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (x40Var == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.OooO00o = x40Var;
            this.OooO0O0 = proxy;
            this.OooO0OO = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public x40 OooO00o() {
        return this.OooO00o;
    }

    public Proxy OooO0O0() {
        return this.OooO0O0;
    }

    public boolean OooO0OO() {
        return this.OooO00o.OooO != null && this.OooO0O0.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof d60) {
            d60 d60Var = (d60) obj;
            if (d60Var.OooO00o.equals(this.OooO00o) && d60Var.OooO0O0.equals(this.OooO0O0) && d60Var.OooO0OO.equals(this.OooO0OO)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.OooO00o.hashCode()) * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0OO.hashCode();
    }

    public String toString() {
        return "Route{" + this.OooO0OO + CssParser.RULE_END;
    }
}
