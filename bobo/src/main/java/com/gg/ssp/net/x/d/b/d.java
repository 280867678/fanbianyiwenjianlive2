package com.gg.ssp.net.x.d.b;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.d.f.e;
import com.gg.ssp.net.x.d.g;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.HashSet;
import org.json.JSONException;

/* compiled from: HttpRetryHandler */
public class d {
    protected static HashSet<Class<?>> b = new HashSet<>();
    protected int a = 2;

    static {
        b.add(com.gg.ssp.net.x.c.d.class);
        b.add(com.gg.ssp.net.x.a.d.class);
        b.add(MalformedURLException.class);
        b.add(URISyntaxException.class);
        b.add(NoRouteToHostException.class);
        b.add(PortUnreachableException.class);
        b.add(ProtocolException.class);
        b.add(NullPointerException.class);
        b.add(FileNotFoundException.class);
        b.add(JSONException.class);
        b.add(UnknownHostException.class);
        b.add(IllegalArgumentException.class);
    }

    public void a(int i) {
        this.a = i;
    }

    public boolean a(e eVar, Throwable th, int i) {
        f.c(th.getMessage(), th);
        if (i > this.a) {
            f.c(eVar.toString());
            f.c("The Max Retry times has been reached!");
            return false;
        } else if (!g.a(eVar.o().b())) {
            f.c(eVar.toString());
            f.c("The Request Method can not be retried.");
            return false;
        } else if (!b.contains(th.getClass())) {
            return true;
        } else {
            f.c(eVar.toString());
            f.c("The Exception can not be retried.");
            return false;
        }
    }
}
