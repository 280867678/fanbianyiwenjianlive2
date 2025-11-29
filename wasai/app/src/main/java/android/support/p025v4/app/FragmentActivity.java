package android.support.p025v4.app;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.ViewModelStore;
import android.arch.lifecycle.ViewModelStoreOwner;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.p033f.SparseArrayCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: android.support.v4.app.FragmentActivity */
/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements ViewModelStoreOwner, ActivityCompat.AbstractC0243a, ActivityCompat.AbstractC0245c {
    static final String ALLOCATED_REQUEST_INDICIES_TAG = "android:support:request_indicies";
    static final String FRAGMENTS_TAG = "android:support:fragments";
    static final int MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS = 65534;
    static final int MSG_RESUME_PENDING = 2;
    static final String NEXT_CANDIDATE_REQUEST_INDEX_TAG = "android:support:next_request_index";
    static final String REQUEST_FRAGMENT_WHO_TAG = "android:support:request_fragment_who";
    private static final String TAG = "FragmentActivity";
    boolean mCreated;
    int mNextCandidateRequestIndex;
    SparseArrayCompat<String> mPendingFragmentActivityResults;
    boolean mRequestedPermissionsFromFragment;
    boolean mResumed;
    boolean mStartedActivityFromFragment;
    boolean mStartedIntentSenderFromFragment;
    private ViewModelStore mViewModelStore;
    final Handler mHandler = new Handler() { // from class: android.support.v4.app.FragmentActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 2) {
                super.handleMessage(message);
                return;
            }
            FragmentActivity.this.onResumeFragments();
            FragmentActivity.this.mFragments.m24767m();
        }
    };
    final FragmentController mFragments = FragmentController.m24788a(new C0234a());
    boolean mStopped = true;

    public void onAttachFragment(Fragment fVar) {
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    /* renamed from: android.support.v4.app.FragmentActivity$b */
    /* loaded from: classes.dex */
    static final class C0235b {

        /* renamed from: a */
        Object f1537a;

        /* renamed from: b */
        ViewModelStore f1538b;

        /* renamed from: c */
        FragmentManagerNonConfig f1539c;

        C0235b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m24781b();
        int i3 = i >> 16;
        if (i3 != 0) {
            int i4 = i3 - 1;
            String a = this.mPendingFragmentActivityResults.m24252a(i4);
            this.mPendingFragmentActivityResults.m24246c(i4);
            if (a == null) {
                Log.w(TAG, "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment a2 = this.mFragments.m24783a(a);
            if (a2 == null) {
                Log.w(TAG, "Activity result no fragment exists for who: " + a);
                return;
            }
            a2.onActivityResult(i & 65535, i2, intent);
            return;
        }
        ActivityCompat.AbstractC0244b a3 = ActivityCompat.m24863a();
        if (a3 == null || !a3.m24852a(this, i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        FragmentManager a = this.mFragments.m24792a();
        boolean e = a.mo24659e();
        if (e && Build.VERSION.SDK_INT <= 25) {
            return;
        }
        if (e || !a.mo24671c()) {
            super.onBackPressed();
        }
    }

    public void supportFinishAfterTransition() {
        ActivityCompat.m24856b(this);
    }

    public void setEnterSharedElementCallback(SharedElementCallback adVar) {
        ActivityCompat.m24859a(this, adVar);
    }

    public void setExitSharedElementCallback(SharedElementCallback adVar) {
        ActivityCompat.m24855b(this, adVar);
    }

    public void supportPostponeEnterTransition() {
        ActivityCompat.m24854c(this);
    }

    public void supportStartPostponedEnterTransition() {
        ActivityCompat.m24853d(this);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.mFragments.m24782a(z);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.mFragments.m24778b(z);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mFragments.m24781b();
        this.mFragments.m24791a(configuration);
    }

    @Override // android.arch.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (getApplication() != null) {
            if (this.mViewModelStore == null) {
                C0235b bVar = (C0235b) getLastNonConfigurationInstance();
                if (bVar != null) {
                    this.mViewModelStore = bVar.f1538b;
                }
                if (this.mViewModelStore == null) {
                    this.mViewModelStore = new ViewModelStore();
                }
            }
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.support.p025v4.app.ComponentActivity, android.arch.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return super.getLifecycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        FragmentManagerNonConfig lVar = null;
        this.mFragments.m24789a((Fragment) null);
        super.onCreate(bundle);
        C0235b bVar = (C0235b) getLastNonConfigurationInstance();
        if (!(bVar == null || bVar.f1538b == null || this.mViewModelStore != null)) {
            this.mViewModelStore = bVar.f1538b;
        }
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable(FRAGMENTS_TAG);
            FragmentController hVar = this.mFragments;
            if (bVar != null) {
                lVar = bVar.f1539c;
            }
            hVar.m24790a(parcelable, lVar);
            if (bundle.containsKey(NEXT_CANDIDATE_REQUEST_INDEX_TAG)) {
                this.mNextCandidateRequestIndex = bundle.getInt(NEXT_CANDIDATE_REQUEST_INDEX_TAG);
                int[] intArray = bundle.getIntArray(ALLOCATED_REQUEST_INDICIES_TAG);
                String[] stringArray = bundle.getStringArray(REQUEST_FRAGMENT_WHO_TAG);
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w(TAG, "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.mPendingFragmentActivityResults = new SparseArrayCompat<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.mPendingFragmentActivityResults.m24248b(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.mPendingFragmentActivityResults == null) {
            this.mPendingFragmentActivityResults = new SparseArrayCompat<>();
            this.mNextCandidateRequestIndex = 0;
        }
        this.mFragments.m24775e();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            return super.onCreatePanelMenu(i, menu) | this.mFragments.m24786a(menu, getMenuInflater());
        }
        return super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.m24784a(view, str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mViewModelStore != null && !isChangingConfigurations()) {
            this.mViewModelStore.m26189a();
        }
        this.mFragments.m24769k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.m24768l();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.mFragments.m24785a(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.mFragments.m24779b(menuItem);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.mFragments.m24780b(menu);
        }
        super.onPanelClosed(i, menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        if (this.mHandler.hasMessages(2)) {
            this.mHandler.removeMessages(2);
            onResumeFragments();
        }
        this.mFragments.m24771i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mFragments.m24781b();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m24781b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.mHandler.sendEmptyMessage(2);
        this.mResumed = true;
        this.mFragments.m24767m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.mHandler.removeMessages(2);
        onResumeFragments();
        this.mFragments.m24767m();
    }

    protected void onResumeFragments() {
        this.mFragments.m24772h();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0 || menu == null) {
            return super.onPreparePanel(i, view, menu);
        }
        return onPrepareOptionsPanel(view, menu) | this.mFragments.m24787a(menu);
    }

    protected boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        FragmentManagerNonConfig d = this.mFragments.m24776d();
        if (d == null && this.mViewModelStore == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C0235b bVar = new C0235b();
        bVar.f1537a = onRetainCustomNonConfigurationInstance;
        bVar.f1538b = this.mViewModelStore;
        bVar.f1539c = d;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        markFragmentsCreated();
        Parcelable c = this.mFragments.m24777c();
        if (c != null) {
            bundle.putParcelable(FRAGMENTS_TAG, c);
        }
        if (this.mPendingFragmentActivityResults.m24250b() > 0) {
            bundle.putInt(NEXT_CANDIDATE_REQUEST_INDEX_TAG, this.mNextCandidateRequestIndex);
            int[] iArr = new int[this.mPendingFragmentActivityResults.m24250b()];
            String[] strArr = new String[this.mPendingFragmentActivityResults.m24250b()];
            for (int i = 0; i < this.mPendingFragmentActivityResults.m24250b(); i++) {
                iArr[i] = this.mPendingFragmentActivityResults.m24243d(i);
                strArr[i] = this.mPendingFragmentActivityResults.m24242e(i);
            }
            bundle.putIntArray(ALLOCATED_REQUEST_INDICIES_TAG, iArr);
            bundle.putStringArray(REQUEST_FRAGMENT_WHO_TAG, strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.m24774f();
        }
        this.mFragments.m24781b();
        this.mFragments.m24767m();
        this.mFragments.m24773g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.m24770j();
    }

    public Object getLastCustomNonConfigurationInstance() {
        C0235b bVar = (C0235b) getLastNonConfigurationInstance();
        if (bVar != null) {
            return bVar.f1537a;
        }
        return null;
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            LoaderManager.m24533a(this).mo24532a(str2, fileDescriptor, printWriter, strArr);
        }
        this.mFragments.m24792a().mo24694a(str, fileDescriptor, printWriter, strArr);
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.m24792a();
    }

    @Deprecated
    public LoaderManager getSupportLoaderManager() {
        return LoaderManager.m24533a(this);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        if (!this.mStartedActivityFromFragment && i != -1) {
            checkForValidRequestCode(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (!this.mStartedActivityFromFragment && i != -1) {
            checkForValidRequestCode(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        if (!this.mStartedIntentSenderFromFragment && i != -1) {
            checkForValidRequestCode(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (!this.mStartedIntentSenderFromFragment && i != -1) {
            checkForValidRequestCode(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    static void checkForValidRequestCode(int i) {
        if ((i & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    @Override // android.support.p025v4.app.ActivityCompat.AbstractC0245c
    public final void validateRequestPermissionsRequestCode(int i) {
        if (!this.mRequestedPermissionsFromFragment && i != -1) {
            checkForValidRequestCode(i);
        }
    }

    @Override // android.app.Activity, android.support.p025v4.app.ActivityCompat.AbstractC0243a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m24781b();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String a = this.mPendingFragmentActivityResults.m24252a(i3);
            this.mPendingFragmentActivityResults.m24246c(i3);
            if (a == null) {
                Log.w(TAG, "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment a2 = this.mFragments.m24783a(a);
            if (a2 == null) {
                Log.w(TAG, "Activity result no fragment exists for who: " + a);
                return;
            }
            a2.onRequestPermissionsResult(i & 65535, strArr, iArr);
        }
    }

    public void startActivityFromFragment(Fragment fVar, Intent intent, int i) {
        startActivityFromFragment(fVar, intent, i, (Bundle) null);
    }

    public void startActivityFromFragment(Fragment fVar, Intent intent, int i, Bundle bundle) {
        this.mStartedActivityFromFragment = true;
        try {
            if (i == -1) {
                ActivityCompat.m24861a(this, intent, -1, bundle);
                return;
            }
            checkForValidRequestCode(i);
            ActivityCompat.m24861a(this, intent, ((allocateRequestIndex(fVar) + 1) << 16) + (i & 65535), bundle);
        } finally {
            this.mStartedActivityFromFragment = false;
        }
    }

    public void startIntentSenderFromFragment(Fragment fVar, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        this.mStartedIntentSenderFromFragment = true;
        try {
            if (i == -1) {
                ActivityCompat.m24860a(this, intentSender, i, intent, i2, i3, i4, bundle);
                return;
            }
            checkForValidRequestCode(i);
            ActivityCompat.m24860a(this, intentSender, ((allocateRequestIndex(fVar) + 1) << 16) + (i & 65535), intent, i2, i3, i4, bundle);
        } finally {
            this.mStartedIntentSenderFromFragment = false;
        }
    }

    private int allocateRequestIndex(Fragment fVar) {
        if (this.mPendingFragmentActivityResults.m24250b() < MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS) {
            while (this.mPendingFragmentActivityResults.m24241f(this.mNextCandidateRequestIndex) >= 0) {
                this.mNextCandidateRequestIndex = (this.mNextCandidateRequestIndex + 1) % MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
            }
            int i = this.mNextCandidateRequestIndex;
            this.mPendingFragmentActivityResults.m24248b(i, fVar.mWho);
            this.mNextCandidateRequestIndex = (this.mNextCandidateRequestIndex + 1) % MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
            return i;
        }
        throw new IllegalStateException("Too many pending Fragment activity results.");
    }

    void requestPermissionsFromFragment(Fragment fVar, String[] strArr, int i) {
        if (i == -1) {
            ActivityCompat.m24857a(this, strArr, i);
            return;
        }
        checkForValidRequestCode(i);
        try {
            this.mRequestedPermissionsFromFragment = true;
            ActivityCompat.m24857a(this, strArr, ((allocateRequestIndex(fVar) + 1) << 16) + (i & 65535));
        } finally {
            this.mRequestedPermissionsFromFragment = false;
        }
    }

    /* renamed from: android.support.v4.app.FragmentActivity$a */
    /* loaded from: classes.dex */
    class C0234a extends FragmentHostCallback<FragmentActivity> {
        public C0234a() {
            super(FragmentActivity.this);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public void mo24759a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public boolean mo24764a(Fragment fVar) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: b */
        public LayoutInflater mo24758b() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        /* renamed from: c */
        public FragmentActivity mo24753g() {
            return FragmentActivity.this;
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: d */
        public void mo24756d() {
            FragmentActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public void mo24763a(Fragment fVar, Intent intent, int i, Bundle bundle) {
            FragmentActivity.this.startActivityFromFragment(fVar, intent, i, bundle);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public void mo24762a(Fragment fVar, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
            FragmentActivity.this.startIntentSenderFromFragment(fVar, intentSender, i, intent, i2, i3, i4, bundle);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public void mo24761a(Fragment fVar, String[] strArr, int i) {
            FragmentActivity.this.requestPermissionsFromFragment(fVar, strArr, i);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: a */
        public boolean mo24760a(String str) {
            return ActivityCompat.m24858a((Activity) FragmentActivity.this, str);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: e */
        public boolean mo24755e() {
            return FragmentActivity.this.getWindow() != null;
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: f */
        public int mo24754f() {
            Window window = FragmentActivity.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // android.support.p025v4.app.FragmentHostCallback
        /* renamed from: b */
        public void mo24757b(Fragment fVar) {
            FragmentActivity.this.onAttachFragment(fVar);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback, android.support.p025v4.app.FragmentContainer
        /* renamed from: a */
        public View mo24765a(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // android.support.p025v4.app.FragmentHostCallback, android.support.p025v4.app.FragmentContainer
        /* renamed from: a */
        public boolean mo24766a() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }
    }

    private void markFragmentsCreated() {
        do {
        } while (markState(getSupportFragmentManager(), Lifecycle.EnumC0016b.CREATED));
    }

    private static boolean markState(FragmentManager jVar, Lifecycle.EnumC0016b bVar) {
        boolean z = false;
        for (Fragment fVar : jVar.mo24664d()) {
            if (fVar != null) {
                if (fVar.getLifecycle().mo26219a().m26220a(Lifecycle.EnumC0016b.STARTED)) {
                    fVar.mLifecycleRegistry.m26217a(bVar);
                    z = true;
                }
                FragmentManager peekChildFragmentManager = fVar.peekChildFragmentManager();
                if (peekChildFragmentManager != null) {
                    z |= markState(peekChildFragmentManager, bVar);
                }
            }
        }
        return z;
    }
}
