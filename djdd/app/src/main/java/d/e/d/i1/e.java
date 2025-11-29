package d.e.d.i1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.w0.f;
import com.shoujiduoduo.dj.R;
import d.e.b.c;
import d.e.d.h1.m;
import d.e.d.h1.n;
import d.e.d.o;
import java.util.List;
import org.json.JSONObject;

/* compiled from: GiftFragment.java */
/* loaded from: classes.dex */
public class e extends n implements AdapterView.OnItemClickListener {
    private static final String d1 = "CommentListFragment";
    protected c c1;

    /* compiled from: GiftFragment.java */
    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemLongClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            return false;
        }
    }

    /* compiled from: GiftFragment.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8814a = new int[q.c.values().length];

        static {
            try {
                f8814a[q.c.VideoGift.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8814a[q.c.SongGift.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8814a[q.c.GiftBang.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8814a[q.c.MyUserFond.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public e() {
        this.f0 = k0.b((int) R.string.gift_list);
    }

    public static e a(q qVar) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.SongGift || cVar == q.c.VideoGift || cVar == q.c.MyUserFond) {
            eVar.I0 = true;
        } else {
            eVar.I0 = false;
        }
        eVar.m(bundle);
        return eVar;
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.SongGift) {
            return c.c("song_gift", qVar.f3681e);
        }
        if (cVar == q.c.VideoGift) {
            return c.c("video_gift", qVar.f3681e);
        }
        if (qVar.f3679c == q.c.MyUserFond) {
            return c.c("user_fond", qVar.f3681e);
        }
        if (cVar == q.c.UserFond) {
            return c.c("bang_tu", qVar.f3681e);
        }
        if (cVar == q.c.GiftBang) {
            return c.c("bang_hot", qVar.f3681e);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        q.c cVar = this.H0.f3678b;
        return (cVar == q.c.SongGift || cVar == q.c.VideoGift || cVar == q.c.MyUserFond) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
        o.b(b());
    }

    public final void a0() {
        e.super.a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        com.duoduo.util.v0.a.a(d1, "onLoadFinished, from " + i2);
        if (!m.b(jSONObject)) {
            List<v> a2 = v.a(jSONObject, "List");
            if (a2 != null) {
                this.z0 = true;
                this.c1.c(a2);
                com.duoduo.util.v0.a.a(d1, "onRefreshFinished, from " + i2);
                return;
            }
            i(0);
            J0();
        }
    }

    public final void c(Bundle bundle) {
        e.super.c(bundle);
        this.H0 = (q) g().getSerializable("request");
        this.c1 = new c(b());
        this.c1.f8781e = true;
        q.c cVar = this.H0.f3679c;
        if (cVar == q.c.SongGift) {
            this.f0 = k0.b((int) R.string.song_gift);
        } else if (cVar == q.c.VideoGift) {
            this.f0 = k0.b((int) R.string.video_gift);
        } else if (cVar == q.c.MyUserFond) {
            this.f0 = k0.b((int) R.string.wallet_gifts);
        } else if (cVar == q.c.GiftBang) {
            this.f0 = k0.b((int) R.string.gift_bang);
        } else if (cVar == q.c.UserFond) {
            this.f0 = k0.b((int) R.string.user_fond);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.a, d.e.d.h1.m
    public void d(View view) {
        super.d(view);
        this.S0.setOnItemClickListener(this);
        this.S0.setOnItemLongClickListener(new a());
        L0().setAdapter((ListAdapter) this.c1);
        L0().addFooterView(LayoutInflater.from(App.d()).inflate(R.layout.list_item_bottom, (ViewGroup) null));
        if (this.H0.f3678b == q.c.User) {
            view.findViewById(R.id.header).setVisibility(8);
        }
        if (this.I0) {
            RootActivity.a(view);
        }
    }

    @Override // d.e.d.h1.m, d.e.d.h1.c
    public void g(int i2) {
        super.g(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        q qVar = this.H0;
        if (qVar == null) {
            return null;
        }
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Fans) {
            return c.b("fans", qVar.f3681e, i2);
        }
        if (cVar == q.c.Follower) {
            return c.b("followers", qVar.f3681e, i2);
        }
        if (cVar == q.c.HotUser) {
            return c.e(i2);
        }
        return null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        v item;
        if (i2 >= 0 && i2 < this.c1.getCount() && (item = this.c1.getItem(i2)) != null) {
            int i3 = b.f8814a[this.H0.f3678b.ordinal()];
            String str = "song_gift_detail";
            if (i3 == 1) {
                str = "video_gift_detail";
            } else if (i3 != 2) {
                if (i3 == 3) {
                    str = "bang_hot_detail";
                } else if (i3 == 4) {
                    str = "user_fond_detail";
                }
            }
            if (this.H0.f3678b != q.c.UserFond) {
                d.a(b()).a(view, str, this.H0.f3681e, item);
            }
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_comment_list;
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<v> a2 = v.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.c1.a(a2);
            com.duoduo.util.v0.a.a("UI SongParser", "No parser content." + a2.size());
        }
    }
}
