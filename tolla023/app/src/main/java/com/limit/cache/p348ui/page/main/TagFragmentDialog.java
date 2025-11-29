package com.limit.cache.p348ui.page.main;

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
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p397d.p398a.AbstractC7252g;
import p426f.p430s.C7510j;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7614v;

/* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog */
/* loaded from: classes.dex */
public final class TagFragmentDialog extends BaseBottomSheetDialog {

    /* renamed from: d */
    private final ArrayList<VideoTag> f24570d = new ArrayList<>();

    /* renamed from: e */
    private ExpandableItemAdapter f24571e;

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$a */
    /* loaded from: classes.dex */
    public static final class C6113a extends AbstractC5583c<ListEntity<MoviesTag>> {
        C6113a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesTag> listEntity) {
            C7603l.m1980e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagFragmentDialog.this.m6255U(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagFragmentDialog$b */
    /* loaded from: classes.dex */
    public static final class C6114b extends GridLayoutManager.AbstractC0659c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f24574b;

        C6114b(GridLayoutManager gridLayoutManager) {
            this.f24574b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagFragmentDialog.this.f24571e;
            boolean z = false;
            if (expandableItemAdapter != null && expandableItemAdapter.getItemViewType(i) == 1) {
                z = true;
            }
            if (z) {
                return 1;
            }
            return this.f24574b.m24920h3();
        }
    }

    /* renamed from: T */
    private final void m6256T() {
        AbstractC7252g<BaseEntity<ListEntity<MoviesTag>>> m7916c = C5594i.m7839b().m7916c();
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.trello.rxlifecycle2.components.support.RxAppCompatActivity");
        m7916c.m2583k(C1493w.m21634f((RxAppCompatActivity) activity)).mo2505d(new C6113a(getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    public static final void m6254V(TagFragmentDialog tagFragmentDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7603l.m1980e(tagFragmentDialog, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagFragmentDialog.f24570d;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<VideoTag> it = tagFragmentDialog.f24570d.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
        }
        if (linkedHashSet.size() > 10) {
            tagFragmentDialog.f24570d.remove(videoTag);
            C7614v.m1957a(linkedHashSet).remove(videoTag.getId());
            checkBox.setChecked(false);
            C1467b0.m21713e(ApplicationC5437b.f23061h, tagFragmentDialog.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7603l.m1981d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7603l.m1984a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagFragmentDialog.f24570d.contains(obj3)) {
                            tagFragmentDialog.f24570d.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagFragmentDialog.f24570d.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagFragmentDialog.f24570d) {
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
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f24571e;
        if (expandableItemAdapter == null) {
            return;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m6252X(TagFragmentDialog tagFragmentDialog, View view) {
        C7603l.m1980e(tagFragmentDialog, "this$0");
        tagFragmentDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public static final void m6251Y(TagFragmentDialog tagFragmentDialog, View view) {
        C7603l.m1980e(tagFragmentDialog, "this$0");
        tagFragmentDialog.m6245e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public static final void m6250Z(TagFragmentDialog tagFragmentDialog, View view) {
        Collection<MultiItemEntity> data;
        C7603l.m1980e(tagFragmentDialog, "this$0");
        tagFragmentDialog.f24570d.clear();
        View view2 = tagFragmentDialog.getView();
        ((Button) (view2 == null ? null : view2.findViewById(R$id.btnCommit))).setText("确认");
        ExpandableItemAdapter expandableItemAdapter = tagFragmentDialog.f24571e;
        if (expandableItemAdapter != null) {
            if (expandableItemAdapter != null) {
                expandableItemAdapter.expandAll();
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagFragmentDialog.f24571e;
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
            ExpandableItemAdapter expandableItemAdapter3 = tagFragmentDialog.f24571e;
            if (expandableItemAdapter3 == null) {
                return;
            }
            expandableItemAdapter3.notifyDataSetChanged();
        }
    }

    /* renamed from: e0 */
    private final void m6245e0() {
        String m2083C;
        if (!NetworkUtils.isConnected(ApplicationC5437b.f23061h)) {
            return;
        }
        if (this.f24570d.isEmpty()) {
            C1467b0.m21713e(getContext(), "请至少选择一个标签");
            return;
        }
        ExpandableItemAdapter expandableItemAdapter = this.f24571e;
        boolean z = false;
        if (expandableItemAdapter != null && expandableItemAdapter.getItemCount() == 0) {
            z = true;
        }
        if (z) {
            C1467b0.m21713e(getContext(), "加载中....");
            m6256T();
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f24570d.iterator();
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
        String str = (String) C7510j.m2108x(linkedHashSet2);
        if (size > 1) {
            str = C7603l.m1974k(str, " 等标签");
        }
        FragmentActivity activity = getActivity();
        m2083C = C7520t.m2083C(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        TagFilterActivity.m6264a1(activity, str, m2083C);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.dialog.BaseBottomSheetDialog
    /* renamed from: Q */
    public int mo6258Q() {
        return super.mo6258Q() - 300;
    }

    /* renamed from: U */
    public final void m6255U(ListEntity<MoviesTag> listEntity) {
        C7603l.m1980e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7603l.m1981d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f24571e = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.m24911q3(new C6114b(gridLayoutManager));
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
            recyclerView2.setAdapter(this.f24571e);
        }
        ExpandableItemAdapter expandableItemAdapter = this.f24571e;
        if (expandableItemAdapter != null) {
            expandableItemAdapter.expandAll();
        }
        ExpandableItemAdapter expandableItemAdapter2 = this.f24571e;
        if (expandableItemAdapter2 == null) {
            return;
        }
        expandableItemAdapter2.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.m1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                TagFragmentDialog.m6254V(TagFragmentDialog.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* renamed from: W */
    public final void m6253W() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.btnFinish))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TagFragmentDialog.m6252X(TagFragmentDialog.this, view3);
            }
        });
        View view3 = getView();
        ((Button) (view3 == null ? null : view3.findViewById(R$id.btnCommit))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                TagFragmentDialog.m6251Y(TagFragmentDialog.this, view4);
            }
        });
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.btnReset);
        }
        ((Button) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                TagFragmentDialog.m6250Z(TagFragmentDialog.this, view5);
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
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.activity_tag, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m6253W();
        C5160h.m9299r0(this).m9355E();
        m6256T();
    }
}
