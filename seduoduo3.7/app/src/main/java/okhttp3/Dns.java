package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p381d.C5127c;

/* loaded from: classes3.dex */
public interface Dns {

    /* renamed from: a */
    public static final Dns f41497a = C5127c.f35100a;

    List<InetAddress> lookup(String str) throws UnknownHostException;
}
