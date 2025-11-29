package org.apache.http.impl.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.NTCredentials;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class NTLMScheme extends AuthSchemeBase {

    /* renamed from: b */
    public final NTLMEngine f43177b;

    /* renamed from: c */
    public State f43178c;

    /* renamed from: d */
    public String f43179d;

    /* loaded from: classes3.dex */
    enum State {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        MSG_TYPE1_GENERATED,
        MSG_TYPE2_RECEVIED,
        MSG_TYPE3_GENERATED,
        FAILED
    }

    public NTLMScheme(NTLMEngine nTLMEngine) {
        Args.m475a(nTLMEngine, "NTLM engine");
        this.f43177b = nTLMEngine;
        this.f43178c = State.UNINITIATED;
        this.f43179d = null;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    /* renamed from: a */
    public void mo1538a(CharArrayBuffer charArrayBuffer, int i, int i2) throws MalformedChallengeException {
        this.f43179d = charArrayBuffer.m443b(i, i2);
        if (this.f43179d.isEmpty()) {
            if (this.f43178c == State.UNINITIATED) {
                this.f43178c = State.CHALLENGE_RECEIVED;
            } else {
                this.f43178c = State.FAILED;
            }
        } else if (this.f43178c.compareTo(State.MSG_TYPE1_GENERATED) < 0) {
            this.f43178c = State.FAILED;
            throw new MalformedChallengeException("Out of sequence NTLM response message");
        } else if (this.f43178c == State.MSG_TYPE1_GENERATED) {
            this.f43178c = State.MSG_TYPE2_RECEVIED;
        }
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: b */
    public boolean mo1542b() {
        State state = this.f43178c;
        return state == State.MSG_TYPE3_GENERATED || state == State.FAILED;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: c */
    public boolean mo1532c() {
        return true;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: d */
    public String mo1531d() {
        return null;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: e */
    public String mo1530e() {
        return "ntlm";
    }

    public NTLMScheme() {
        this(new NTLMEngineImpl());
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: a */
    public Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        String str;
        try {
            NTCredentials nTCredentials = (NTCredentials) credentials;
            State state = this.f43178c;
            if (state != State.FAILED) {
                if (state == State.CHALLENGE_RECEIVED) {
                    str = this.f43177b.mo1635a(nTCredentials.m2082c(), nTCredentials.m2080e());
                    this.f43178c = State.MSG_TYPE1_GENERATED;
                } else if (state == State.MSG_TYPE2_RECEVIED) {
                    str = this.f43177b.mo1634a(nTCredentials.m2081d(), nTCredentials.getPassword(), nTCredentials.m2082c(), nTCredentials.m2080e(), this.f43179d);
                    this.f43178c = State.MSG_TYPE3_GENERATED;
                } else {
                    throw new AuthenticationException("Unexpected state: " + this.f43178c);
                }
                CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
                if (m1656f()) {
                    charArrayBuffer.m450a("Proxy-Authorization");
                } else {
                    charArrayBuffer.m450a("Authorization");
                }
                charArrayBuffer.m450a(": NTLM ");
                charArrayBuffer.m450a(str);
                return new BufferedHeader(charArrayBuffer);
            }
            throw new AuthenticationException("NTLM authentication failed");
        } catch (ClassCastException unused) {
            throw new InvalidCredentialsException("Credentials cannot be used for NTLM authentication: " + credentials.getClass().getName());
        }
    }
}
