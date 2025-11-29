package co.tinode.tinodesdk.account;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.AccountManager;
import android.accounts.NetworkErrorException;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;

/* loaded from: classes2.dex */
public class TinodeAccountService extends Service {
    public static final String EXTRA_ADDING_ACCOUNT = "addNewAccount";
    public static final String EXTRA_CONFIRM_CREDENTIALS = "confirmCredentials";
    private static final String TAG = "TinodeAccountService";
    private Authenticator mAuthenticator;

    @Override // android.app.Service
    public void onCreate() {
        Log.i(TAG, "TinodeAccountService created");
        this.mAuthenticator = new Authenticator(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.i(TAG, "TinodeAccountService destroyed");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mAuthenticator.getIBinder();
    }

    /* loaded from: classes2.dex */
    public class Authenticator extends AbstractAccountAuthenticator {
        private static final String TAG = "TinodeAuthenticator";
        private final Context mContext;

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) throws NetworkErrorException {
            return null;
        }

        public Authenticator(Context context) {
            super(context);
            this.mContext = context;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) throws NetworkErrorException {
            Log.d(TAG, "addAccount, accountType=" + str + "; tokenType=" + str2);
            Intent intent = new Intent(this.mContext, JCCoreBasicActivity.class);
            intent.putExtra("accountType", str);
            intent.putExtra(TinodeAccountService.EXTRA_ADDING_ACCOUNT, true);
            intent.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            bundle2.putParcelable("intent", intent);
            return bundle2;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) throws NetworkErrorException {
            Log.d(TAG, "getAuthToken: " + str + "/" + account.type);
            if (!str.equals(Utils.TOKEN_TYPE)) {
                Log.e(TAG, "Invalid token type " + str + "; expected " + Utils.TOKEN_TYPE);
                Bundle bundle2 = new Bundle();
                bundle2.putString("errorMessage", "invalid authTokenType");
                return bundle2;
            }
            Bundle bundle3 = new Bundle();
            AccountManager accountManager = AccountManager.get(this.mContext);
            String peekAuthToken = accountManager.peekAuthToken(account, str);
            if (TextUtils.isEmpty(peekAuthToken)) {
                TextUtils.isEmpty(accountManager.getPassword(account));
            }
            if (!TextUtils.isEmpty(peekAuthToken)) {
                bundle3.putString("authAccount", account.name);
                bundle3.putString("accountType", account.type);
                bundle3.putString("authtoken", peekAuthToken);
            } else {
                Intent intent = new Intent(this.mContext, JCCoreBasicActivity.class);
                intent.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
                bundle3.putParcelable("intent", intent);
            }
            return bundle3;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public String getAuthTokenLabel(String str) {
            Log.d(TAG, "getAuthTokenLabel()");
            return null;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
            Log.d(TAG, "updateCredentials()");
            Intent intent = new Intent(this.mContext, JCCoreBasicActivity.class);
            intent.putExtra("authAccount", account.name);
            intent.putExtra(TinodeAccountService.EXTRA_CONFIRM_CREDENTIALS, false);
            Bundle bundle2 = new Bundle();
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            bundle2.putParcelable("intent", intent);
            return bundle2;
        }

        @Override // android.accounts.AbstractAccountAuthenticator
        public Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) throws NetworkErrorException {
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", false);
            return bundle;
        }
    }
}
