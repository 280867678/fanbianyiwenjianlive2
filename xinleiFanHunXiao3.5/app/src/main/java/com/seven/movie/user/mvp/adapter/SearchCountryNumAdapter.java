package com.seven.movie.user.mvp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.user.C5753R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.slf4j.Marker;

/* loaded from: classes6.dex */
public class SearchCountryNumAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private Context mContext;
    private OnItemClickListener mOnItemClickListener;
    private LinkedHashMap<Integer, String> keys = new LinkedHashMap<>();
    private List<String> datas = new ArrayList();

    /* loaded from: classes6.dex */
    public interface OnItemClickListener {
        void OnItemClickListener(String str);
    }

    /* loaded from: classes6.dex */
    public class MyViewHolder_ViewBinding implements Unbinder {
        private MyViewHolder target;

        @UiThread
        public MyViewHolder_ViewBinding(MyViewHolder myViewHolder, View view) {
            this.target = myViewHolder;
            myViewHolder.tvState = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_state, "field 'tvState'", TextView.class);
            myViewHolder.tvNum = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_num, "field 'tvNum'", TextView.class);
            myViewHolder.divion = Utils.findRequiredView(view, C5753R.C5758id.divion, "field 'divion'");
        }

        @Override // butterknife.Unbinder
        @CallSuper
        public void unbind() {
            MyViewHolder myViewHolder = this.target;
            if (myViewHolder != null) {
                this.target = null;
                myViewHolder.tvState = null;
                myViewHolder.tvNum = null;
                myViewHolder.divion = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    public SearchCountryNumAdapter(Context context) {
        this.mContext = context;
    }

    public void setPosKey(LinkedHashMap<Integer, String> linkedHashMap) {
        this.keys = linkedHashMap;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setData(List<String> list) {
        this.datas.clear();
        this.datas.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.mContext).inflate(C5753R.C5760layout.search_item, viewGroup, false));
    }

    public void onBindViewHolder(MyViewHolder myViewHolder, final int i) {
        String[] split = this.datas.get(i).split(CommonUtils.COMMA_STR);
        if (split.length > 2) {
            myViewHolder.tvState.setText(split[1]);
            String str = split[0];
            TextView textView = myViewHolder.tvNum;
            textView.setText(Marker.ANY_NON_NULL_MARKER + str);
            int i2 = i + 1;
            if (i2 >= this.datas.size()) {
                i2 = this.datas.size() - 1;
            }
            if (this.keys.get(Integer.valueOf(i2)) != null) {
                myViewHolder.divion.setVisibility(8);
            } else {
                myViewHolder.divion.setVisibility(0);
            }
            myViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.adapter.SearchCountryNumAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (SearchCountryNumAdapter.this.mOnItemClickListener != null) {
                        SearchCountryNumAdapter.this.mOnItemClickListener.OnItemClickListener((String) SearchCountryNumAdapter.this.datas.get(i));
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.datas.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        @BindView(2131427573)
        View divion;
        @BindView(2131428685)
        TextView tvNum;
        @BindView(2131428773)
        TextView tvState;

        MyViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
