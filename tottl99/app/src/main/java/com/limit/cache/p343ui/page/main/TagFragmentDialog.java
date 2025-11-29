package com.limit.cache.p343ui.page.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.dialog.BaseBottomSheetDialog;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p393d.p394a.AbstractC6883g;
import p423f.p427s.C7141j;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7244u;

/* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog */
/* loaded from: classes.dex */
public final class TagFragmentDialog extends BaseBottomSheetDialog {

    /* renamed from: d */
    private final ArrayList<VideoTag> f21790d = new ArrayList<>();

    /* renamed from: e */
    private ExpandableItemAdapter f21791e;

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$a */
    /* loaded from: classes.dex */
    public static final class C5807a extends AbstractC5445c<ListEntity<MoviesTag>> {
        C5807a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesTag> listEntity) {
            C7234l.m30617e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagFragmentDialog.this.mo21517P(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$b */
    /* loaded from: classes.dex */
    public static final class C5808b extends GridLayoutManager.AbstractC0642c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f21794b;

        C5808b(GridLayoutManager gridLayoutManager) {
            this.f21794b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0642c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagFragmentDialog.this.f21791e;
            boolean z = false;
            if (expandableItemAdapter != null && expandableItemAdapter.getItemViewType(i) == 1) {
                z = true;
            }
            if (z) {
                return 1;
            }
            return this.f21794b.mo3668h3();
        }
    }

    /* renamed from: O */
    private final void m25773O() {
        AbstractC6883g<BaseEntity<ListEntity<MoviesTag>>> mo21028c = C5456i.m24297b().mo21028c();
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        mo21028c.mo24599k(C1459v.m7424f((RxAppCompatActivity) activity)).mo24598d(new C5807a(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public static final void m25774Q(TagFragmentDialog tagFragmentDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7234l.m30617e(tagFragmentDialog, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagFragmentDialog.f21790d;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<VideoTag> it = tagFragmentDialog.f21790d.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
        }
        if (linkedHashSet.size() > 10) {
            tagFragmentDialog.f21790d.remove(videoTag);
            C7244u.m30640a(linkedHashSet).remove(videoTag.getId());
            checkBox.setChecked(false);
            C1465z.m7463e(ApplicationC5319b.f20658h, tagFragmentDialog.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7234l.m30616d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7234l.m30613a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagFragmentDialog.f21790d.contains(obj3)) {
                            tagFragmentDialog.f21790d.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagFragmentDialog.f21790d.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagFragmentDialog.f21790d) {
            String id2 = videoTag3.getId();
            if (id2 != null) {
                hashSet.add(id2);
            }
        }
        View view2 = null;
        if (hashSet.size() > 0) {
            View view3 = tagFragmentDialog.getView();
            ((Button) (view3 == null ? null : view3.findViewById(R$id.btnCommit))).setText("确认(" + hashSet.size() + ')');
            View view4 = tagFragmentDialog.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.btnCommit);
            }
            ((Button) view2).setClickable(true);
        } else {
            View view5 = tagFragmentDialog.getView();
            ((Button) (view5 == null ? null : view5.findViewById(R$id.btnCommit))).setText("确认");
            View view6 = tagFragmentDialog.getView();
            if (view6 != null) {
                view2 = view6.findViewById(R$id.btnCommit);
            }
            ((Button) view2).setClickable(false);
        }
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f21791e;
        if (expandableItemAdapter == null) {
            return;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m25775S(TagFragmentDialog tagFragmentDialog, View view) {
        C7234l.m30617e(tagFragmentDialog, "this$0");
        tagFragmentDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m25776T(TagFragmentDialog tagFragmentDialog, View view) {
        C7234l.m30617e(tagFragmentDialog, "this$0");
        tagFragmentDialog.m25782Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m25777U(TagFragmentDialog tagFragmentDialog, View view) {
        Collection<MultiItemEntity> data;
        C7234l.m30617e(tagFragmentDialog, "this$0");
        tagFragmentDialog.f21790d.clear();
        View view2 = tagFragmentDialog.getView();
        ((Button) (view2 == null ? null : view2.findViewById(R$id.btnCommit))).setText("确认");
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f21791e;
        if (expandableItemAdapter != null) {
            if (expandableItemAdapter != null) {
                expandableItemAdapter.expandAll();
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagFragmentDialog.f21791e;
            if (expandableItemAdapter2 != null && (data = expandableItemAdapter2.getData()) != null) {
                for (MultiItemEntity multiItemEntity : data) {
                    if (multiItemEntity instanceof VideoTag) {
                        ((VideoTag) multiItemEntity).setSelected(false);
                    }
                    if (multiItemEntity instanceof MoviesTag) {
                        ((MoviesTag) multiItemEntity).setSelectedCount(0);
                    }
                }
            }
            ExpandableItemAdapter expandableItemAdapter3 = tagFragmentDialog.f21791e;
            if (expandableItemAdapter3 == null) {
                return;
            }
            expandableItemAdapter3.notifyDataSetChanged();
        }
    }

    /* renamed from: Z */
    private final void m25782Z() {
        String m30499A;
        if (!NetworkUtils.isConnected(ApplicationC5319b.f20658h)) {
            return;
        }
        if (this.f21790d.isEmpty()) {
            C1465z.m7463e(getContext(), "请至少选择一个标签");
            return;
        }
        ExpandableItemAdapter expandableItemAdapter = this.f21791e;
        boolean z = false;
        if (expandableItemAdapter != null && expandableItemAdapter.getItemCount() == 0) {
            z = true;
        }
        if (z) {
            C1465z.m7463e(getContext(), "加载中....");
            m25773O();
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f21790d.iterator();
        while (it.hasNext()) {
            VideoTag next = it.next();
            String id = next.getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
            String title = next.getTitle();
            if (title != null) {
                linkedHashSet2.add(title);
            }
        }
        int size = linkedHashSet2.size();
        String str = (String) C7141j.m30477v(linkedHashSet2);
        if (size > 1) {
            str = C7234l.m30623k(str, " 等标签");
        }
        FragmentActivity activity = getActivity();
        m30499A = C7151t.m30499A(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        TagFilterActivity.m25762Q0(activity, str, m30499A);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: M */
    public int mo12496M() {
        return super.mo12496M() - 300;
    }

    /* renamed from: P */
    public final void mo21517P(ListEntity<MoviesTag> listEntity) {
        C7234l.m30617e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7234l.m30616d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f21791e = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.mo3671q3(new C5808b(gridLayoutManager));
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.tagRv));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.tagRv);
        }
        RecyclerView recyclerView2 = (RecyclerView) view2;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f21791e);
        }
        ExpandableItemAdapter expandableItemAdapter = this.f21791e;
        if (expandableItemAdapter != null) {
            expandableItemAdapter.expandAll();
        }
        ExpandableItemAdapter expandableItemAdapter2 = this.f21791e;
        if (expandableItemAdapter2 == null) {
            return;
        }
        expandableItemAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.b1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                TagFragmentDialog.m25774Q(TagFragmentDialog.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* renamed from: R */
    public final void mo21518R() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.btnFinish))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TagFragmentDialog.m25775S(TagFragmentDialog.this, view3);
            }
        });
        View view3 = getView();
        ((Button) (view3 == null ? null : view3.findViewById(R$id.btnCommit))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                TagFragmentDialog.m25776T(TagFragmentDialog.this, view4);
            }
        });
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.btnReset);
        }
        ((Button) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                TagFragmentDialog.m25777U(TagFragmentDialog.this, view5);
            }
        });
    }

    @Override // com.basics.frame.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.friend_dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.activity_tag, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        mo21518R();
        C5062h.m22687r0(this).mo18432E();
        m25773O();
    }
}
