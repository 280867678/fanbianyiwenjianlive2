package sakura.bottommenulibrary.bottompopfragmentmenu;

import android.app.Activity;
import android.app.DialogFragment;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import sakura.bottommenulibrary.C7434a;
import sakura.bottommenulibrary.bottompopfragmentmenu.MenuItem;

/* loaded from: classes2.dex */
public class BottomMenuFragment extends DialogFragment {

    /* renamed from: b */
    private Activity f26465b;

    /* renamed from: c */
    private AbstractC7443a f26466c;

    /* renamed from: a */
    private final String f26464a = "BottomMenuFragment";

    /* renamed from: d */
    private boolean f26467d = false;

    /* renamed from: e */
    private String f26468e = "";

    /* renamed from: f */
    private List<MenuItem> f26469f = new ArrayList();

    /* renamed from: sakura.bottommenulibrary.bottompopfragmentmenu.BottomMenuFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7443a {
        /* renamed from: a */
        void mo38a(TextView textView, int i);
    }

    public BottomMenuFragment(Activity activity) {
        this.f26465b = activity;
    }

    /* renamed from: a */
    public BottomMenuFragment m40a(MenuItem aVar) {
        this.f26469f.add(aVar);
        return this;
    }

    /* renamed from: a */
    public void m43a() {
        show(this.f26465b.getFragmentManager(), "BottomMenuFragment");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().getWindow().setWindowAnimations(C7434a.C7440f.menu_animation);
        View inflate = layoutInflater.inflate(C7434a.C7439e.fragment_bottom_menu, viewGroup, false);
        ((TextView) inflate.findViewById(C7434a.C7438d.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: sakura.bottommenulibrary.bottompopfragmentmenu.BottomMenuFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Log.i("BottomMenuFragment", "onClick: tv_cancel");
                BottomMenuFragment.this.dismiss();
            }
        });
        if (this.f26467d) {
            this.f26469f.add(0, new MenuItem(this.f26468e, MenuItem.EnumC7444a.COMMON));
        }
        ListView listView = (ListView) inflate.findViewById(C7434a.C7438d.lv_menu);
        listView.setAdapter((ListAdapter) new MenuItemAdapter(getActivity().getBaseContext(), this.f26469f));
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: sakura.bottommenulibrary.bottompopfragmentmenu.BottomMenuFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                Log.i("BottomMenuFragment", "onClick: ");
                if (BottomMenuFragment.this.f26466c == null) {
                    return;
                }
                if (!BottomMenuFragment.this.f26467d || i != 0) {
                    BottomMenuFragment.this.f26466c.mo38a((TextView) view.findViewById(C7434a.C7438d.menu_item), i);
                    BottomMenuFragment.this.dismiss();
                }
            }
        });
        return inflate;
    }

    /* renamed from: a */
    public BottomMenuFragment m42a(AbstractC7443a aVar) {
        this.f26466c = aVar;
        return this;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Log.i("BottomMenuFragment", "onDestroyView: ");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        Log.i("BottomMenuFragment", "onAttach: ");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        Log.i("BottomMenuFragment", "onDetach: ");
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        Log.i("BottomMenuFragment", "onStart: ");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        getDialog().getWindow().setLayout(displayMetrics.widthPixels, getDialog().getWindow().getAttributes().height);
        WindowManager.LayoutParams attributes = getDialog().getWindow().getAttributes();
        attributes.gravity = 80;
        getDialog().getWindow().setAttributes(attributes);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        getView().setAnimation(AnimationUtils.loadAnimation(getActivity(), C7434a.C7435a.menu_disappear));
        super.onStop();
    }
}
