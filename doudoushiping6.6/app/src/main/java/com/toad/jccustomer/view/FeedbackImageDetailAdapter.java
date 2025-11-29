package com.toad.jccustomer.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.toad.jccustomer.C14030R;
import java.util.ArrayList;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class FeedbackImageDetailAdapter extends BaseAdapter {

    /* renamed from: a */
    public ArrayList<String> f48782a = new ArrayList<>();

    /* renamed from: b */
    public Context f48783b;

    /* renamed from: c */
    public LayoutInflater f48784c;

    /* renamed from: d */
    public OnGridInterface f48785d;

    /* loaded from: classes5.dex */
    public interface OnGridInterface {
        void onItemClick(int i);
    }

    public FeedbackImageDetailAdapter(Context context, OnGridInterface onGridInterface) {
        this.f48783b = context;
        this.f48785d = onGridInterface;
        this.f48784c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f48782a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f48782a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f48784c.inflate(C14030R.C14034layout.jccustomer_item_image, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) view.findViewById(C14030R.C14033id.iv_image);
        imageView.setVisibility(0);
        ((ImageView) view.findViewById(C14030R.C14033id.iv_remove)).setVisibility(8);
        ((ImageView) view.findViewById(C14030R.C14033id.iv_add)).setVisibility(8);
        Glide.with(this.f48783b).load(this.f48782a.get(i)).apply(new RequestOptions()).into(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackImageDetailAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                OnGridInterface onGridInterface = FeedbackImageDetailAdapter.this.f48785d;
                if (onGridInterface != null) {
                    onGridInterface.onItemClick(i);
                }
            }
        });
        return view;
    }
}
