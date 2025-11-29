package d.e.d.e1;

import android.support.v4.app.FragmentActivity;
import android.widget.ImageView;
import com.duoduo.data.model.s;
import com.duoduo.util.u0.b;
import com.shoujiduoduo.dj.R;
import d.e.d.v0.a.a;
import d.e.d.v0.a.c.c;
import java.util.ArrayList;

/* compiled from: HotSongMenuListAdapter.java */
/* loaded from: classes.dex */
public class f extends a<s> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.layout.list_item_hot_song_menu, new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(c cVar, s sVar, int i2) {
        b.c(sVar.b(), (ImageView) cVar.c(R.id.iv_cover), R.drawable.icon_default_song_menu);
        cVar.a(R.id.tv_title, sVar.f3701d);
    }
}
