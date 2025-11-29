package b.c.a.d;

import android.content.Context;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public List<b> f2611a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public b.c.a.b.a f2612b;

    /* renamed from: c  reason: collision with root package name */
    public ListView f2613c;

    public a(Context context, ListView listView) {
        b.c.a.b.a aVar = new b.c.a.b.a(context, R.layout.imageview_list, this.f2611a);
        this.f2612b = aVar;
        this.f2613c = listView;
        listView.setAdapter((ListAdapter) aVar);
    }
}
