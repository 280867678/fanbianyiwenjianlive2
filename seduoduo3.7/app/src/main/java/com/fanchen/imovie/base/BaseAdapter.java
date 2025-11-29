package com.fanchen.imovie.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fanchen.imovie.entity.face.ISearchWord;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseAdapter extends RecyclerView.Adapter {

    /* renamed from: c */
    public LayoutInflater f12791c;

    /* renamed from: d */
    public List<ISearchWord> f12792d;

    /* renamed from: e */
    public OnItemClickListener f12793e;

    /* renamed from: com.fanchen.imovie.base.BaseAdapter$1 */
    /* loaded from: classes.dex */
    public class RunnableC29171 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f12794a;
        public final /* synthetic */ BaseAdapter this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.f12792d = new ArrayList(this.f12794a);
            this.this$0.m37425e();
        }
    }

    /* renamed from: com.fanchen.imovie.base.BaseAdapter$2 */
    /* loaded from: classes.dex */
    public class RunnableC29182 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f12795a;

        /* renamed from: b */
        public final /* synthetic */ int f12796b;
        public final /* synthetic */ BaseAdapter this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.f12792d.addAll(this.f12795a);
            BaseAdapter baseAdapter = this.this$0;
            baseAdapter.m37433b(this.f12796b, baseAdapter.f12792d.size());
        }
    }

    /* loaded from: classes.dex */
    public static class GridLayoutManagerWrapper extends GridLayoutManager {
        public GridLayoutManagerWrapper(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: a */
        public int mo31597a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return super.mo31597a(i, recycler, state);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: b */
        public int mo31596b(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return super.mo31596b(i, recycler, state);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
                return 0;
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: e */
        public void mo31595e(RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                super.mo31595e(recycler, state);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class LinearLayoutManagerWrapper extends LinearLayoutManager {
        public LinearLayoutManagerWrapper(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i, i2);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: a */
        public int mo31597a(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return super.mo31597a(i, recycler, state);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: b */
        public int mo31596b(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                return super.mo31596b(i, recycler, state);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
                return 0;
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: e */
        public void mo31595e(RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                super.mo31595e(recycler, state);
            } catch (IndexOutOfBoundsException e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        /* renamed from: a */
        void m31594a(List<?> list, View view, int i);
    }

    /* renamed from: a */
    public abstract RecyclerView.ViewHolder m31603a(View view, int i);

    /* renamed from: a */
    public abstract void m31602a(RecyclerView.ViewHolder viewHolder, List<ISearchWord> list, int i, int i2);

    /* renamed from: f */
    public abstract int m31598f(int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public RecyclerView.ViewHolder mo8887b(ViewGroup viewGroup, int i) {
        return m31603a(this.f12791c.inflate(m31598f(i), viewGroup, false), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void mo8886b(RecyclerView.ViewHolder viewHolder, final int i) {
        int b = mo20543b(i);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.fanchen.imovie.base.BaseAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BaseAdapter.this.f12793e != null && BaseAdapter.this.f12792d != null) {
                    int size = BaseAdapter.this.f12792d.size();
                    int i2 = i;
                    if (size > i2 && i2 >= 0) {
                        BaseAdapter.this.f12793e.m31594a(BaseAdapter.this.f12792d, view, i);
                    }
                }
            }
        });
        List<ISearchWord> list = this.f12792d;
        if (list != null && list.size() > i) {
            m31602a(viewHolder, this.f12792d, b, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        List<ISearchWord> list = this.f12792d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
