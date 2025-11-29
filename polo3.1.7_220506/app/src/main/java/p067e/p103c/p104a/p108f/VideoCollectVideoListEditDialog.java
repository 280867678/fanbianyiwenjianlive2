package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.helper.ItemTouchHelper;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.InputMethodUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.q0 */
/* loaded from: classes.dex */
public class VideoCollectVideoListEditDialog extends AbsDialog implements View.OnClickListener, OnRefreshListener, OnLoadMoreListener, BaseListViewAdapter.AbstractC0888a<VideoBean> {

    /* renamed from: b */
    public int f12844b;

    /* renamed from: c */
    public Context f12845c;

    /* renamed from: d */
    public TextView f12846d;

    /* renamed from: e */
    public TextView f12847e;

    /* renamed from: f */
    public TextView f12848f;

    /* renamed from: g */
    public EditText f12849g;

    /* renamed from: h */
    public TextView f12850h;

    /* renamed from: i */
    public RecyclerView f12851i;

    /* renamed from: j */
    public SmartRefreshLayout f12852j;

    /* renamed from: k */
    public MultipleStatusLayout f12853k;

    /* renamed from: l */
    public LinearLayout f12854l;

    /* renamed from: m */
    public TextView f12855m;

    /* renamed from: n */
    public LinearLayout f12856n;

    /* renamed from: o */
    public LinearLayout f12857o;

    /* renamed from: p */
    public VideoCollectVideoListEditAdapter f12858p;

    /* renamed from: q */
    public AbstractC4160d f12859q;

    /* renamed from: r */
    public boolean f12860r;

    /* renamed from: s */
    public int f12861s;

    /* renamed from: t */
    public boolean f12862t;

    /* renamed from: u */
    public String f12863u;

    /* renamed from: v */
    public List<VideoBean> f12864v;

    /* renamed from: w */
    public CheckBox f12865w;

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* renamed from: e.c.a.f.q0$a */
    /* loaded from: classes.dex */
    public class C4157a implements TextWatcher {
        public C4157a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (TextUtils.isEmpty(charSequence.toString())) {
                HttpUtil.m9735b("getForSelectVideoList");
                VideoCollectVideoListEditDialog.this.m9862a("");
            }
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* renamed from: e.c.a.f.q0$b */
    /* loaded from: classes.dex */
    public class C4158b extends ItemTouchHelper.Callback {
        public C4158b() {
        }

        @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            viewHolder.itemView.setAlpha(1.0f);
        }

        @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
        public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }
            return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }

        @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            try {
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = viewHolder2.getAdapterPosition();
                if (adapterPosition < adapterPosition2) {
                    int i = adapterPosition;
                    while (i < adapterPosition2) {
                        int i2 = i + 1;
                        Collections.swap(VideoCollectVideoListEditDialog.this.f12858p.getItems(), i, i2);
                        i = i2;
                    }
                } else {
                    for (int i3 = adapterPosition; i3 > adapterPosition2; i3--) {
                        Collections.swap(VideoCollectVideoListEditDialog.this.f12858p.getItems(), i3, i3 - 1);
                    }
                }
                VideoCollectVideoListEditDialog.this.f12858p.notifyItemMoved(adapterPosition, adapterPosition2);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }

        @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
        public void onSelectedChanged(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
            super.onSelectedChanged(viewHolder, i);
            if (viewHolder != null && i != 0) {
                viewHolder.itemView.setAlpha(0.5f);
                viewHolder.itemView.setBackgroundColor(VideoCollectVideoListEditDialog.this.getContext().getResources().getColor(R.color.color_ccf6f7f8));
            }
        }

        @Override // android.support.p004v7.widget.helper.ItemTouchHelper.Callback
        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* renamed from: e.c.a.f.q0$c */
    /* loaded from: classes.dex */
    public class C4159c extends HttpCallback {
        public C4159c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            VideoCollectVideoListEditDialog.this.m9841s();
            VideoCollectVideoListEditDialog.this.m9838v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            VideoCollectVideoListEditDialog.this.m9841s();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoCollectVideoListEditDialog.this.getContext(), str);
            }
            VideoCollectVideoListEditDialog.this.m9838v();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            VideoCollectVideoListEditDialog.this.m9841s();
            VideoCollectVideoListEditDialog.this.m9837w();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectVideoListEditDialog.this.m9841s();
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                    String string = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List<VideoBean> parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            VideoCollectVideoListEditDialog.this.m9853c(false);
                        } else {
                            if (VideoCollectVideoListEditDialog.this.f12864v != null && !VideoCollectVideoListEditDialog.this.f12864v.isEmpty()) {
                                for (VideoBean videoBean : parseArray) {
                                    videoBean.setSelected(false);
                                    int i = 0;
                                    while (true) {
                                        if (i >= VideoCollectVideoListEditDialog.this.f12864v.size()) {
                                            break;
                                        } else if (((VideoBean) VideoCollectVideoListEditDialog.this.f12864v.get(i)).getId() == videoBean.getId()) {
                                            videoBean.setSelected(true);
                                            break;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (VideoCollectVideoListEditDialog.this.f12861s == 1) {
                                VideoCollectVideoListEditDialog.this.f12858p.refreshAddItems(parseArray);
                            } else {
                                VideoCollectVideoListEditDialog.this.f12858p.addItems(parseArray);
                            }
                            VideoCollectVideoListEditDialog.this.m9856b(true);
                            VideoCollectVideoListEditDialog.this.f12861s++;
                        }
                    } else {
                        VideoCollectVideoListEditDialog.this.m9853c(false);
                    }
                } else {
                    VideoCollectVideoListEditDialog.this.m9853c(false);
                }
                VideoCollectVideoListEditDialog.this.m9839u();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: VideoCollectVideoListEditDialog.java */
    /* renamed from: e.c.a.f.q0$d */
    /* loaded from: classes.dex */
    public interface AbstractC4160d {
        /* renamed from: a */
        void mo9835a(List<VideoBean> list);
    }

    public VideoCollectVideoListEditDialog(@NonNull Context context, int i, List<VideoBean> list) {
        this(context, R.style.SlideDialog);
        try {
            this.f12845c = context;
            this.f12844b = i;
            this.f12864v.addAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    /* renamed from: c */
    public final void m9855c(Window window) {
        try {
            this.f12846d = (TextView) window.findViewById(R.id.tv_title);
            this.f12847e = (TextView) window.findViewById(R.id.tv_sub_title);
            this.f12848f = (TextView) window.findViewById(R.id.tv_save);
            this.f12848f.setOnClickListener(this);
            this.f12849g = (EditText) window.findViewById(R.id.et_search);
            this.f12850h = (TextView) window.findViewById(R.id.btn_search);
            this.f12851i = (RecyclerView) window.findViewById(R.id.recyclerView);
            this.f12852j = (SmartRefreshLayout) window.findViewById(R.id.smartRefreshLayout);
            this.f12853k = (MultipleStatusLayout) window.findViewById(R.id.multipleStatusLayout);
            this.f12854l = (LinearLayout) window.findViewById(R.id.layout_select_all);
            this.f12855m = (TextView) window.findViewById(R.id.btn_collect_action);
            m9856b(false);
            this.f12855m.setOnClickListener(this);
            this.f12856n = (LinearLayout) window.findViewById(R.id.layout_search);
            this.f12857o = (LinearLayout) window.findViewById(R.id.layout_bottom_fun);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f12851i.setLayoutManager(linearLayoutManager);
            this.f12858p = new VideoCollectVideoListEditAdapter(this.f12844b);
            this.f12858p.setOnItemClickListener(this);
            this.f12851i.setAdapter(this.f12858p);
            this.f12865w = (CheckBox) window.findViewById(R.id.cb_all);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_video_collect_list_edit;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return (ScreenUtil.m9203a(this.f12845c) * 4) / 5;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    /* renamed from: h */
    public final void m9852h() {
        this.f12849g.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.c.a.f.q
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return VideoCollectVideoListEditDialog.this.m9867a(textView, i, keyEvent);
            }
        });
        this.f12849g.addTextChangedListener(new C4157a());
        this.f12850h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCollectVideoListEditDialog.this.m9869a(view);
            }
        });
    }

    /* renamed from: i */
    public final int m9851i() {
        int i = 0;
        for (int i2 = 0; i2 < this.f12858p.getItemCount(); i2++) {
            VideoBean videoBean = (VideoBean) this.f12858p.getItems().get(i2);
            if (videoBean != null && videoBean.isSelected()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: j */
    public final int m9850j() {
        List<VideoBean> list = this.f12864v;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f12864v.size();
    }

    /* renamed from: k */
    public final boolean m9849k() {
        return m9850j() > 20;
    }

    /* renamed from: l */
    public final boolean m9848l() {
        return m9850j() >= 20;
    }

    /* renamed from: m */
    public final void m9847m() {
        String trim = this.f12849g.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m9102c(getContext(), getContext().getResources().getString(R.string.key_word_empty_hint));
        } else {
            m9862a(trim);
        }
    }

    /* renamed from: n */
    public final void m9846n() {
        this.f12853k.m20141a();
        HttpUtil.m9733b(this.f12863u, this.f12861s, new C4159c());
    }

    /* renamed from: o */
    public void m9845o() {
        if (!this.f12860r && this.f12862t) {
            this.f12860r = true;
            m9846n();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CheckBox checkBox;
        if (view.getId() == R.id.tv_save || view.getId() == R.id.btn_collect_action) {
            try {
                if (this.f12844b == 2) {
                    int size = this.f12864v.size();
                    if (size > 0) {
                        for (int i = size - 1; i >= 0; i--) {
                            if (this.f12864v.get(i).isSelected()) {
                                this.f12864v.remove(i);
                            }
                        }
                    }
                } else if (this.f12844b == 3) {
                    List items = this.f12858p.getItems();
                    this.f12864v.clear();
                    this.f12864v.addAll(items);
                }
                dismiss();
                if (this.f12859q != null) {
                    this.f12859q.mo9835a(this.f12864v);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (view.getId() == R.id.layout_select_all) {
            this.f12865w.setChecked(!checkBox.isChecked());
            m9861a(this.f12865w.isChecked());
        }
    }

    /* renamed from: p */
    public void m9844p() {
        if (!this.f12860r) {
            this.f12860r = true;
            this.f12861s = 1;
            m9853c(true);
            m9846n();
        }
    }

    /* renamed from: q */
    public final void m9843q() {
        int i = m9851i();
        this.f12855m.setEnabled(i > 0 && i < this.f12858p.getItemCount());
    }

    /* renamed from: r */
    public final void m9842r() {
        try {
            int j = m9850j();
            boolean z = false;
            this.f12846d.setText(String.format("%s(%s/%s)", getContext().getString(R.string.str_work_list), String.valueOf(j), String.valueOf(20)));
            TextView textView = this.f12855m;
            if (j > 0) {
                z = true;
            }
            textView.setEnabled(z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: s */
    public void m9841s() {
        try {
            this.f12860r = false;
            this.f12852j.m18524d();
            this.f12852j.m18534b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnConfirmListener(AbstractC4160d dVar) {
        this.f12859q = dVar;
    }

    /* renamed from: t */
    public final void m9840t() {
        new ItemTouchHelper(new C4158b()).attachToRecyclerView(this.f12851i);
    }

    /* renamed from: u */
    public void m9839u() {
        try {
            if (this.f12858p != null && this.f12858p.getItemCount() == 0) {
                this.f12853k.m20131c();
                m9856b(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m9838v() {
        try {
            if (this.f12858p != null && this.f12858p.getItemCount() == 0) {
                this.f12853k.m20128d();
                m9856b(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: w */
    public void m9837w() {
        try {
            if (this.f12858p != null && this.f12858p.getItemCount() == 0) {
                this.f12853k.m20124f();
                m9856b(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: x */
    public final void m9836x() {
        ToastUtil.m9102c(getContext(), String.format("加入合集的視頻不能超過%s个", String.valueOf(20)));
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        m9855c(window);
        int i = this.f12844b;
        if (i == 1) {
            m9842r();
            this.f12847e.setText(getContext().getString(R.string.str_add_video_to_collect_hint));
            this.f12848f.setVisibility(8);
            this.f12856n.setVisibility(0);
            this.f12857o.setVisibility(0);
            this.f12854l.setVisibility(4);
            this.f12855m.setText(getContext().getString(R.string.str_add_collect));
            this.f12852j.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
            this.f12852j.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
            this.f12852j.m18537a((OnRefreshListener) this);
            this.f12852j.m18538a((OnLoadMoreListener) this);
            this.f12853k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.f.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCollectVideoListEditDialog.this.m9860b(view);
                }
            });
            this.f12852j.m18551a();
            m9852h();
        } else if (i == 2) {
            this.f12846d.setText(String.format("%s(%s/%s)", getContext().getString(R.string.str_work_list), String.valueOf(this.f12864v.size()), String.valueOf(20)));
            this.f12847e.setText(getContext().getString(R.string.str_remove_video_from_collect_hint));
            this.f12848f.setVisibility(8);
            this.f12856n.setVisibility(8);
            this.f12857o.setVisibility(0);
            this.f12854l.setVisibility(4);
            this.f12855m.setText(getContext().getString(R.string.str_remove_collect));
            this.f12852j.m18519e(false);
            this.f12858p.refreshAddItems(this.f12864v);
        } else if (i == 3) {
            this.f12846d.setText(getContext().getString(R.string.str_adjust_order));
            this.f12847e.setText(getContext().getString(R.string.str_adjust_order_hint));
            this.f12848f.setVisibility(0);
            this.f12856n.setVisibility(8);
            this.f12857o.setVisibility(8);
            this.f12852j.m18519e(false);
            this.f12858p.refreshAddItems(this.f12864v);
            m9840t();
        }
    }

    /* renamed from: a */
    public /* synthetic */ boolean m9867a(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        HttpUtil.m9735b("getForSelectVideoList");
        m9847m();
        return true;
    }

    public VideoCollectVideoListEditDialog(@NonNull Context context, int i) {
        super(context, i);
        this.f12860r = false;
        this.f12861s = 1;
        this.f12862t = true;
        this.f12863u = "";
        this.f12864v = new ArrayList();
    }

    /* renamed from: a */
    public /* synthetic */ void m9869a(View view) {
        m9847m();
    }

    /* renamed from: a */
    public final void m9862a(String str) {
        this.f12863u = str;
        InputMethodUtil.m9082a(getContext(), this.f12849g);
        this.f12851i.smoothScrollToPosition(0);
        this.f12852j.m18551a();
    }

    /* renamed from: a */
    public final void m9861a(boolean z) {
        try {
            Iterator it = this.f12858p.getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoBean videoBean = (VideoBean) it.next();
                if (!z) {
                    videoBean.setSelected(false);
                    m9854c(videoBean);
                } else if (m9849k()) {
                    m9836x();
                    break;
                } else {
                    videoBean.setSelected(true);
                    m9866a(videoBean);
                }
            }
            this.f12858p.notifyDataSetChanged();
            m9842r();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m9845o();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, VideoBean videoBean, int i) {
        try {
            boolean z = false;
            if (this.f12844b == 1) {
                if (!m9848l() || m9859b(videoBean)) {
                    videoBean.setSelected(!videoBean.isSelected());
                    if (videoBean.isSelected()) {
                        m9866a(videoBean);
                    } else {
                        m9854c(videoBean);
                    }
                    CheckBox checkBox = this.f12865w;
                    if (m9851i() == this.f12858p.getItemCount()) {
                        z = true;
                    }
                    checkBox.setChecked(z);
                    this.f12858p.notifyDataSetChanged();
                    m9842r();
                    return;
                }
                m9836x();
            } else if (this.f12844b == 2) {
                if (!videoBean.isSelected()) {
                    z = true;
                }
                videoBean.setSelected(z);
                this.f12858p.notifyDataSetChanged();
                m9843q();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m9853c(boolean z) {
        this.f12852j.m18522d(z);
        this.f12852j.m18515g();
        this.f12862t = z;
    }

    /* renamed from: c */
    public final void m9854c(VideoBean videoBean) {
        List<VideoBean> list = this.f12864v;
        if (!(list == null || list.isEmpty())) {
            for (int size = this.f12864v.size() - 1; size >= 0; size--) {
                if (this.f12864v.get(size).getId() == videoBean.getId()) {
                    this.f12864v.remove(size);
                }
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m9860b(View view) {
        this.f12852j.m18551a();
    }

    /* renamed from: b */
    public final void m9856b(boolean z) {
        boolean z2 = false;
        if (z) {
            VideoCollectVideoListEditAdapter videoCollectVideoListEditAdapter = this.f12858p;
            if (videoCollectVideoListEditAdapter == null || videoCollectVideoListEditAdapter.getItemCount() <= 0) {
                this.f12854l.setVisibility(4);
                return;
            }
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < this.f12858p.getItemCount(); i3++) {
                VideoBean videoBean = (VideoBean) this.f12858p.getItems().get(i3);
                if (videoBean != null) {
                    if (!videoBean.isSelected()) {
                        i++;
                    } else {
                        i2++;
                    }
                }
            }
            if (m9850j() + i <= 20) {
                this.f12854l.setVisibility(0);
                this.f12854l.setOnClickListener(this);
                CheckBox checkBox = this.f12865w;
                if (i2 == this.f12858p.getItemCount()) {
                    z2 = true;
                }
                checkBox.setChecked(z2);
                m9842r();
                return;
            }
            this.f12854l.setVisibility(4);
            return;
        }
        this.f12854l.setVisibility(4);
        this.f12855m.setEnabled(false);
    }

    /* renamed from: a */
    public final void m9866a(VideoBean videoBean) {
        if (this.f12864v == null) {
            return;
        }
        if (m9849k()) {
            m9836x();
            return;
        }
        for (int i = 0; i < this.f12864v.size(); i++) {
            if (this.f12864v.get(i).getId() == videoBean.getId()) {
                return;
            }
        }
        this.f12864v.add(videoBean);
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m9844p();
    }

    /* renamed from: b */
    public final boolean m9859b(VideoBean videoBean) {
        List<VideoBean> list = this.f12864v;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.f12864v.size(); i++) {
                if (this.f12864v.get(i).getId() == videoBean.getId()) {
                    return true;
                }
            }
        }
        return false;
    }
}
