package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.adapter.VideoCollectVideoListEditAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.k.a0;
import e.f.a.d.e0;
import e.f.a.d.m0;
import e.f.a.d.r;
import e.r.a.a.a.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectVideoListEditDialog.java */
/* loaded from: classes.dex */
public class q0 extends e.f.a.a.a implements View.OnClickListener, e.r.a.a.e.d, e.r.a.a.e.b, BaseListViewAdapter.a<VideoBean> {

    /* renamed from: b  reason: collision with root package name */
    public int f8423b;

    /* renamed from: c  reason: collision with root package name */
    public Context f8424c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8425d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8426e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f8427f;

    /* renamed from: g  reason: collision with root package name */
    public EditText f8428g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8429h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f8430i;
    public SmartRefreshLayout j;
    public MultipleStatusLayout k;
    public LinearLayout l;
    public TextView m;
    public LinearLayout n;
    public LinearLayout o;
    public VideoCollectVideoListEditAdapter p;
    public d q;
    public boolean r;
    public int s;
    public boolean t;
    public String u;
    public List<VideoBean> v;
    public CheckBox w;

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (TextUtils.isEmpty(charSequence.toString())) {
                e.c.a.i.d.b("getForSelectVideoList");
                q0.this.a("");
            }
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* loaded from: classes.dex */
    public class b extends ItemTouchHelper.Callback {
        public b() {
        }

        @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setAlpha(1.0f);
        }

        @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
        public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }
            return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }

        @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            try {
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = viewHolder2.getAdapterPosition();
                if (adapterPosition < adapterPosition2) {
                    int i2 = adapterPosition;
                    while (i2 < adapterPosition2) {
                        int i3 = i2 + 1;
                        Collections.swap(q0.this.p.getItems(), i2, i3);
                        i2 = i3;
                    }
                } else {
                    for (int i4 = adapterPosition; i4 > adapterPosition2; i4--) {
                        Collections.swap(q0.this.p.getItems(), i4, i4 - 1);
                    }
                }
                q0.this.p.notifyItemMoved(adapterPosition, adapterPosition2);
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
                return true;
            }
        }

        @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
        public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i2) {
            super.onSelectedChanged(viewHolder, i2);
            if (viewHolder != null && i2 != 0) {
                viewHolder.itemView.setAlpha(0.5f);
                viewHolder.itemView.setBackgroundColor(q0.this.getContext().getResources().getColor(R.color.color_ccf6f7f8));
            }
        }

        @Override // android.support.v7.widget.helper.ItemTouchHelper.Callback
        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i2) {
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            q0.this.s();
            q0.this.v();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            q0.this.s();
            if (!TextUtils.isEmpty(str)) {
                m0.c(q0.this.getContext(), str);
            }
            q0.this.v();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            q0.this.s();
            q0.this.w();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                q0.this.s();
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                    String string = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List<VideoBean> parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            q0.this.c(false);
                        } else {
                            if (q0.this.v != null && !q0.this.v.isEmpty()) {
                                for (VideoBean videoBean : parseArray) {
                                    videoBean.setSelected(false);
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= q0.this.v.size()) {
                                            break;
                                        } else if (((VideoBean) q0.this.v.get(i2)).getId() == videoBean.getId()) {
                                            videoBean.setSelected(true);
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                            }
                            if (q0.this.s == 1) {
                                q0.this.p.refreshAddItems(parseArray);
                            } else {
                                q0.this.p.addItems(parseArray);
                            }
                            q0.this.b(true);
                            q0.this.s++;
                        }
                    } else {
                        q0.this.c(false);
                    }
                } else {
                    q0.this.c(false);
                }
                q0.this.u();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(List<VideoBean> list);
    }

    public q0(@NonNull Context context, int i2, List<VideoBean> list) {
        this(context, R.style.SlideDialog);
        try {
            this.f8424c = context;
            this.f8423b = i2;
            this.v.addAll(list);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    public final void c(Window window) {
        try {
            this.f8425d = (TextView) window.findViewById(R.id.tv_title);
            this.f8426e = (TextView) window.findViewById(R.id.tv_sub_title);
            this.f8427f = (TextView) window.findViewById(R.id.tv_save);
            this.f8427f.setOnClickListener(this);
            this.f8428g = (EditText) window.findViewById(R.id.et_search);
            this.f8429h = (TextView) window.findViewById(R.id.btn_search);
            this.f8430i = (RecyclerView) window.findViewById(R.id.recyclerView);
            this.j = (SmartRefreshLayout) window.findViewById(R.id.smartRefreshLayout);
            this.k = (MultipleStatusLayout) window.findViewById(R.id.multipleStatusLayout);
            this.l = (LinearLayout) window.findViewById(R.id.layout_select_all);
            this.m = (TextView) window.findViewById(R.id.btn_collect_action);
            b(false);
            this.m.setOnClickListener(this);
            this.n = (LinearLayout) window.findViewById(R.id.layout_search);
            this.o = (LinearLayout) window.findViewById(R.id.layout_bottom_fun);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f8430i.setLayoutManager(linearLayoutManager);
            this.p = new VideoCollectVideoListEditAdapter(this.f8423b);
            this.p.setOnItemClickListener(this);
            this.f8430i.setAdapter(this.p);
            this.w = (CheckBox) window.findViewById(R.id.cb_all);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_video_collect_list_edit;
    }

    @Override // e.f.a.a.a
    public int e() {
        return (e0.a(this.f8424c) * 4) / 5;
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public final void h() {
        this.f8428g.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.c.a.f.q
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return q0.this.a(textView, i2, keyEvent);
            }
        });
        this.f8428g.addTextChangedListener(new a());
        this.f8429h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q0.this.a(view);
            }
        });
    }

    public final int i() {
        int i2 = 0;
        for (int i3 = 0; i3 < this.p.getItemCount(); i3++) {
            VideoBean videoBean = (VideoBean) this.p.getItems().get(i3);
            if (videoBean != null && videoBean.isSelected()) {
                i2++;
            }
        }
        return i2;
    }

    public final int j() {
        List<VideoBean> list = this.v;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.v.size();
    }

    public final boolean k() {
        return j() > 20;
    }

    public final boolean l() {
        return j() >= 20;
    }

    public final void m() {
        String trim = this.f8428g.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(getContext(), getContext().getResources().getString(R.string.key_word_empty_hint));
        } else {
            a(trim);
        }
    }

    public final void n() {
        this.k.a();
        e.c.a.i.d.b(this.u, this.s, new c());
    }

    public void o() {
        if (!this.r && this.t) {
            this.r = true;
            n();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CheckBox checkBox;
        if (view.getId() == R.id.tv_save || view.getId() == R.id.btn_collect_action) {
            try {
                if (this.f8423b == 2) {
                    int size = this.v.size();
                    if (size > 0) {
                        for (int i2 = size - 1; i2 >= 0; i2--) {
                            if (this.v.get(i2).isSelected()) {
                                this.v.remove(i2);
                            }
                        }
                    }
                } else if (this.f8423b == 3) {
                    List items = this.p.getItems();
                    this.v.clear();
                    this.v.addAll(items);
                }
                dismiss();
                if (this.q != null) {
                    this.q.a(this.v);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.layout_select_all) {
            this.w.setChecked(!checkBox.isChecked());
            a(this.w.isChecked());
        }
    }

    public void p() {
        if (!this.r) {
            this.r = true;
            this.s = 1;
            c(true);
            n();
        }
    }

    public final void q() {
        int i2 = i();
        this.m.setEnabled(i2 > 0 && i2 < this.p.getItemCount());
    }

    public final void r() {
        try {
            int j = j();
            boolean z = false;
            this.f8425d.setText(String.format("%s(%s/%s)", getContext().getString(R.string.str_work_list), String.valueOf(j), String.valueOf(20)));
            TextView textView = this.m;
            if (j > 0) {
                z = true;
            }
            textView.setEnabled(z);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void s() {
        try {
            this.r = false;
            this.j.d();
            this.j.b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setOnConfirmListener(d dVar) {
        this.q = dVar;
    }

    public final void t() {
        new ItemTouchHelper(new b()).attachToRecyclerView(this.f8430i);
    }

    public void u() {
        try {
            if (this.p != null && this.p.getItemCount() == 0) {
                this.k.c();
                b(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void v() {
        try {
            if (this.p != null && this.p.getItemCount() == 0) {
                this.k.d();
                b(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void w() {
        try {
            if (this.p != null && this.p.getItemCount() == 0) {
                this.k.f();
                b(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void x() {
        m0.c(getContext(), String.format("加入合集的視頻不能超過%s个", String.valueOf(20)));
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        int i2 = this.f8423b;
        if (i2 == 1) {
            r();
            this.f8426e.setText(getContext().getString(R.string.str_add_video_to_collect_hint));
            this.f8427f.setVisibility(8);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.l.setVisibility(4);
            this.m.setText(getContext().getString(R.string.str_add_collect));
            this.j.a(a0.b(getContext()));
            this.j.a(a0.a(getContext()));
            this.j.a((e.r.a.a.e.d) this);
            this.j.a((e.r.a.a.e.b) this);
            this.k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.f.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q0.this.b(view);
                }
            });
            this.j.a();
            h();
        } else if (i2 == 2) {
            this.f8425d.setText(String.format("%s(%s/%s)", getContext().getString(R.string.str_work_list), String.valueOf(this.v.size()), String.valueOf(20)));
            this.f8426e.setText(getContext().getString(R.string.str_remove_video_from_collect_hint));
            this.f8427f.setVisibility(8);
            this.n.setVisibility(8);
            this.o.setVisibility(0);
            this.l.setVisibility(4);
            this.m.setText(getContext().getString(R.string.str_remove_collect));
            this.j.e(false);
            this.p.refreshAddItems(this.v);
        } else if (i2 == 3) {
            this.f8425d.setText(getContext().getString(R.string.str_adjust_order));
            this.f8426e.setText(getContext().getString(R.string.str_adjust_order_hint));
            this.f8427f.setVisibility(0);
            this.n.setVisibility(8);
            this.o.setVisibility(8);
            this.j.e(false);
            this.p.refreshAddItems(this.v);
            t();
        }
    }

    public /* synthetic */ boolean a(TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 3) {
            return false;
        }
        e.c.a.i.d.b("getForSelectVideoList");
        m();
        return true;
    }

    public q0(@NonNull Context context, int i2) {
        super(context, i2);
        this.r = false;
        this.s = 1;
        this.t = true;
        this.u = "";
        this.v = new ArrayList();
    }

    public /* synthetic */ void a(View view) {
        m();
    }

    public final void a(String str) {
        this.u = str;
        r.a(getContext(), this.f8428g);
        this.f8430i.smoothScrollToPosition(0);
        this.j.a();
    }

    public final void a(boolean z) {
        try {
            Iterator it = this.p.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoBean videoBean = (VideoBean) it.next();
                if (!z) {
                    videoBean.setSelected(false);
                    c(videoBean);
                } else if (k()) {
                    x();
                    break;
                } else {
                    videoBean.setSelected(true);
                    a(videoBean);
                }
            }
            this.p.notifyDataSetChanged();
            r();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        o();
    }

    public void a(View view, VideoBean videoBean, int i2) {
        try {
            boolean z = false;
            if (this.f8423b == 1) {
                if (!l() || b(videoBean)) {
                    videoBean.setSelected(!videoBean.isSelected());
                    if (videoBean.isSelected()) {
                        a(videoBean);
                    } else {
                        c(videoBean);
                    }
                    CheckBox checkBox = this.w;
                    if (i() == this.p.getItemCount()) {
                        z = true;
                    }
                    checkBox.setChecked(z);
                    this.p.notifyDataSetChanged();
                    r();
                    return;
                }
                x();
            } else if (this.f8423b == 2) {
                if (!videoBean.isSelected()) {
                    z = true;
                }
                videoBean.setSelected(z);
                this.p.notifyDataSetChanged();
                q();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(boolean z) {
        this.j.d(z);
        this.j.g();
        this.t = z;
    }

    public final void c(VideoBean videoBean) {
        List<VideoBean> list = this.v;
        if (!(list == null || list.isEmpty())) {
            for (int size = this.v.size() - 1; size >= 0; size--) {
                if (this.v.get(size).getId() == videoBean.getId()) {
                    this.v.remove(size);
                }
            }
        }
    }

    public /* synthetic */ void b(View view) {
        this.j.a();
    }

    public final void b(boolean z) {
        boolean z2 = false;
        if (z) {
            VideoCollectVideoListEditAdapter videoCollectVideoListEditAdapter = this.p;
            if (videoCollectVideoListEditAdapter == null || videoCollectVideoListEditAdapter.getItemCount() <= 0) {
                this.l.setVisibility(4);
                return;
            }
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < this.p.getItemCount(); i4++) {
                VideoBean videoBean = (VideoBean) this.p.getItems().get(i4);
                if (videoBean != null) {
                    if (!videoBean.isSelected()) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
            }
            if (j() + i2 <= 20) {
                this.l.setVisibility(0);
                this.l.setOnClickListener(this);
                CheckBox checkBox = this.w;
                if (i3 == this.p.getItemCount()) {
                    z2 = true;
                }
                checkBox.setChecked(z2);
                r();
                return;
            }
            this.l.setVisibility(4);
            return;
        }
        this.l.setVisibility(4);
        this.m.setEnabled(false);
    }

    public final void a(VideoBean videoBean) {
        if (this.v == null) {
            return;
        }
        if (k()) {
            x();
            return;
        }
        for (int i2 = 0; i2 < this.v.size(); i2++) {
            if (this.v.get(i2).getId() == videoBean.getId()) {
                return;
            }
        }
        this.v.add(videoBean);
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        p();
    }

    public final boolean b(VideoBean videoBean) {
        List<VideoBean> list = this.v;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.v.size(); i2++) {
                if (this.v.get(i2).getId() == videoBean.getId()) {
                    return true;
                }
            }
        }
        return false;
    }
}
