package com.yanzhenjie.permission.runtime;

import androidx.annotation.NonNull;
import com.yanzhenjie.permission.RequestExecutor;
import com.yanzhenjie.permission.bridge.BridgeRequest;
import com.yanzhenjie.permission.bridge.RequestManager;
import com.yanzhenjie.permission.checker.DoubleChecker;
import com.yanzhenjie.permission.checker.PermissionChecker;
import com.yanzhenjie.permission.checker.StandardChecker;
import com.yanzhenjie.permission.source.Source;
import com.yanzhenjie.permission.task.TaskExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes10.dex */
public class MRequest extends BaseRequest implements RequestExecutor, BridgeRequest.Callback {
    private List<String> mDeniedPermissions;
    private List<String> mPermissions;
    private Source mSource;
    private static final PermissionChecker STANDARD_CHECKER = new StandardChecker();
    private static final PermissionChecker DOUBLE_CHECKER = new DoubleChecker();

    /* JADX INFO: Access modifiers changed from: package-private */
    public MRequest(Source source) {
        super(source);
        this.mSource = source;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public PermissionRequest permission(@NonNull String... strArr) {
        this.mPermissions = new ArrayList();
        this.mPermissions.addAll(Arrays.asList(strArr));
        return this;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public PermissionRequest permission(@NonNull String[]... strArr) {
        this.mPermissions = new ArrayList();
        for (String[] strArr2 : strArr) {
            this.mPermissions.addAll(Arrays.asList(strArr2));
        }
        return this;
    }

    @Override // com.yanzhenjie.permission.runtime.PermissionRequest
    public void start() {
        this.mPermissions = BaseRequest.filterPermissions(this.mPermissions);
        this.mDeniedPermissions = BaseRequest.getDeniedPermissions(STANDARD_CHECKER, this.mSource, this.mPermissions);
        if (this.mDeniedPermissions.size() > 0) {
            List<String> rationalePermissions = BaseRequest.getRationalePermissions(this.mSource, this.mDeniedPermissions);
            if (rationalePermissions.size() > 0) {
                showRationale(rationalePermissions, this);
            } else {
                execute();
            }
        } else {
            onCallback();
        }
    }

    @Override // com.yanzhenjie.permission.RequestExecutor
    public void execute() {
        BridgeRequest bridgeRequest = new BridgeRequest(this.mSource);
        bridgeRequest.setType(2);
        bridgeRequest.setPermissions(this.mDeniedPermissions);
        bridgeRequest.setCallback(this);
        RequestManager.get().add(bridgeRequest);
    }

    @Override // com.yanzhenjie.permission.RequestExecutor
    public void cancel() {
        onCallback();
    }

    @Override // com.yanzhenjie.permission.bridge.BridgeRequest.Callback
    public void onCallback() {
        new TaskExecutor<List<String>>(this.mSource.getContext()) { // from class: com.yanzhenjie.permission.runtime.MRequest.1
            /* JADX INFO: Access modifiers changed from: protected */
            public List<String> doInBackground(Void... voidArr) {
                return BaseRequest.getDeniedPermissions(MRequest.DOUBLE_CHECKER, MRequest.this.mSource, MRequest.this.mPermissions);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void onFinish(List<String> list) {
                if (list.isEmpty()) {
                    MRequest mRequest = MRequest.this;
                    mRequest.callbackSucceed(mRequest.mPermissions);
                    return;
                }
                MRequest.this.callbackFailed(list);
            }
        }.execute();
    }
}
