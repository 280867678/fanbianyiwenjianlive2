package d.l.c;

import java.util.Comparator;
import org.apache.http.NameValuePair;

/* loaded from: classes.dex */
final class q1 implements Comparator<NameValuePair> {
    /* renamed from: a */
    public int compare(NameValuePair nameValuePair, NameValuePair nameValuePair2) {
        return nameValuePair.getName().compareTo(nameValuePair2.getName());
    }
}
