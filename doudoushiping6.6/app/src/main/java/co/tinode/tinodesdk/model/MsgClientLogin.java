package co.tinode.tinodesdk.model;

import co.tinode.tinodesdk.JCCoreInterface;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class MsgClientLogin {
    public int appId;
    public Credential[] cred;

    /* renamed from: id */
    public String f3979id;
    public String scheme;
    public String secret;

    public MsgClientLogin() {
    }

    public MsgClientLogin(String str, String str2, String str3) {
        this.f3979id = str;
        this.scheme = str2;
        this.secret = str3;
        this.appId = JCCoreInterface.getInstance().getJcAppConfigData().getAppId();
    }

    public void Login(String str, String str2) {
        this.scheme = str;
        this.secret = str2;
    }

    @AbstractC4752n
    public void addCred(Credential credential) {
        Credential[] credentialArr = this.cred;
        if (credentialArr == null) {
            this.cred = new Credential[1];
        } else {
            this.cred = (Credential[]) Arrays.copyOf(credentialArr, credentialArr.length + 1);
        }
        Credential[] credentialArr2 = this.cred;
        credentialArr2[credentialArr2.length - 1] = credential;
    }
}
