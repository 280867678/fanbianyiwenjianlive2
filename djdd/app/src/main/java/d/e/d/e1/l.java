package d.e.d.e1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.ImageView;
import com.duoduo.data.model.s;
import com.shoujiduoduo.dj.R;
import d.e.d.v0.a.c.c;
import java.util.ArrayList;

/* compiled from: SongMenuListAdapter.java */
/* loaded from: classes.dex */
public class l extends d.e.d.v0.a.a<s> {

    /* renamed from: i  reason: collision with root package name */
    private b f8383i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuListAdapter.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f8384a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8385b;

        a(s sVar, int i2) {
            this.f8384a = sVar;
            this.f8385b = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (l.this.f8383i != null) {
                l.this.f8383i.a(this.f8384a, this.f8385b);
            }
        }
    }

    /* compiled from: SongMenuListAdapter.java */
    /* loaded from: classes.dex */
    interface b {
        void a(s sVar, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.layout.list_item_song_menu, new ArrayList());
    }

    public void a(b bVar) {
        this.f8383i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(c cVar, s sVar, int i2) {
        if (sVar.f3698a) {
            cVar.d(R.id.iv_cover, R.drawable.icon_create_song_menu);
            cVar.c(R.id.iv_option, false);
            cVar.c(R.id.tv_subtitle, false);
        } else {
            cVar.c(R.id.tv_subtitle, true);
            cVar.a(R.id.tv_subtitle, sVar.f3706i + "首");
            com.duoduo.util.u0.b.c(sVar.b(), (ImageView) cVar.c(R.id.iv_cover), R.drawable.icon_default_song_menu);
            cVar.c(R.id.iv_option, true);
            cVar.a(R.id.iv_option, (View.OnClickListener) new a(sVar, i2));
        }
        cVar.a(R.id.tv_title, sVar.f3701d);
    }
}
