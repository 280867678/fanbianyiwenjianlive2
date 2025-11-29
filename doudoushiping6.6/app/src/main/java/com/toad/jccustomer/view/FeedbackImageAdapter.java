package com.toad.jccustomer.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.toad.jccustomer.C14030R;
import java.io.File;
import java.util.ArrayList;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes5.dex */
public class FeedbackImageAdapter extends BaseAdapter {

    /* renamed from: a */
    public ArrayList<String> f48778a = new ArrayList<>();

    /* renamed from: b */
    public Context f48779b;

    /* renamed from: c */
    public LayoutInflater f48780c;

    /* renamed from: d */
    public OnGridInterface f48781d;

    /* loaded from: classes5.dex */
    public interface OnGridInterface {
        void onAddClick();

        void onItemClick(int i);
    }

    public FeedbackImageAdapter(Context context, OnGridInterface onGridInterface) {
        this.f48779b = context;
        this.f48781d = onGridInterface;
        this.f48780c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f48778a.size() >= 5) {
            return 5;
        }
        return this.f48778a.size() + 1;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f48778a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f48780c.inflate(C14030R.C14034layout.jccustomer_item_image, (ViewGroup) null);
        }
        ImageView imageView = (ImageView) view.findViewById(C14030R.C14033id.iv_add);
        ImageView imageView2 = (ImageView) view.findViewById(C14030R.C14033id.iv_remove);
        ImageView imageView3 = (ImageView) view.findViewById(C14030R.C14033id.iv_image);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
        if (this.f48778a.size() == i) {
            imageView3.setVisibility(8);
            imageView2.setVisibility(8);
            imageView.setVisibility(0);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackImageAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    OnGridInterface onGridInterface = FeedbackImageAdapter.this.f48781d;
                    if (onGridInterface != null) {
                        onGridInterface.onAddClick();
                    }
                }
            });
            imageView3.setOnClickListener(null);
        } else {
            imageView3.setVisibility(0);
            imageView2.setVisibility(0);
            imageView.setVisibility(8);
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackImageAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FeedbackImageAdapter feedbackImageAdapter = FeedbackImageAdapter.this;
                    int i2 = i;
                    if (feedbackImageAdapter == null) {
                        throw null;
                    } else if (i2 >= 0 && i2 < feedbackImageAdapter.f48778a.size()) {
                        feedbackImageAdapter.f48778a.remove(i2);
                        feedbackImageAdapter.notifyDataSetChanged();
                    }
                }
            });
            Glide.with(this.f48779b).load(new File(this.f48778a.get(i))).apply(new RequestOptions()).into(imageView3);
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackImageAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    OnGridInterface onGridInterface = FeedbackImageAdapter.this.f48781d;
                    if (onGridInterface != null) {
                        onGridInterface.onItemClick(i);
                    }
                }
            });
            linearLayout.setOnClickListener(null);
        }
        return view;
    }
}
