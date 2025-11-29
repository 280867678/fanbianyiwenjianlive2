package com.amazonaws.services.cognitoidentityprovider;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.regions.Region;
import com.amazonaws.services.cognitoidentityprovider.model.AddCustomAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AddCustomAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminAddUserToGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminConfirmSignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminConfirmSignUpResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminCreateUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDeleteUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableProviderForUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableProviderForUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminDisableUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminEnableUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminEnableUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminForgetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetDeviceResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminGetUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminInitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminInitiateAuthResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminLinkProviderForUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminLinkProviderForUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListDevicesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListDevicesResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListGroupsForUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListGroupsForUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListUserAuthEventsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminListUserAuthEventsResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminRemoveUserFromGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminResetUserPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminResetUserPasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminRespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminRespondToAuthChallengeResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserMFAPreferenceResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserPasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminSetUserSettingsResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateAuthEventFeedbackRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateAuthEventFeedbackResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateDeviceStatusRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateDeviceStatusResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUpdateUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUserGlobalSignOutRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AdminUserGlobalSignOutResult;
import com.amazonaws.services.cognitoidentityprovider.model.AssociateSoftwareTokenRequest;
import com.amazonaws.services.cognitoidentityprovider.model.AssociateSoftwareTokenResult;
import com.amazonaws.services.cognitoidentityprovider.model.ChangePasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ChangePasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmDeviceResult;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmForgotPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmForgotPasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmSignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ConfirmSignUpResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateGroupResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateIdentityProviderRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateIdentityProviderResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateResourceServerRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateResourceServerResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserImportJobRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserImportJobResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolClientRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolClientResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolDomainRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolDomainResult;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.CreateUserPoolResult;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteIdentityProviderRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteResourceServerRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolClientRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolDomainRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolDomainResult;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DeleteUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeIdentityProviderRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeIdentityProviderResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeResourceServerRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeResourceServerResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeRiskConfigurationRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeRiskConfigurationResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserImportJobRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserImportJobResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolClientRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolClientResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolDomainRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolDomainResult;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.DescribeUserPoolResult;
import com.amazonaws.services.cognitoidentityprovider.model.ForgetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ForgotPasswordRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ForgotPasswordResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetCSVHeaderRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetCSVHeaderResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetDeviceResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetGroupResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetIdentityProviderByIdentifierRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetIdentityProviderByIdentifierResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetSigningCertificateRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetSigningCertificateResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUICustomizationRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetUICustomizationResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserAttributeVerificationCodeResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserPoolMfaConfigRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserPoolMfaConfigResult;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GetUserResult;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutResult;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthRequest;
import com.amazonaws.services.cognitoidentityprovider.model.InitiateAuthResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListDevicesResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListGroupsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListGroupsResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListIdentityProvidersRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListIdentityProvidersResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListResourceServersRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListResourceServersResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListTagsForResourceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListTagsForResourceResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserImportJobsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserImportJobsResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolClientsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolClientsResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListUserPoolsResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersInGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersInGroupResult;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ListUsersResult;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.ResendConfirmationCodeResult;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.RespondToAuthChallengeResult;
import com.amazonaws.services.cognitoidentityprovider.model.SetRiskConfigurationRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetRiskConfigurationResult;
import com.amazonaws.services.cognitoidentityprovider.model.SetUICustomizationRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUICustomizationResult;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserMFAPreferenceResult;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserPoolMfaConfigRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserPoolMfaConfigResult;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SetUserSettingsResult;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpRequest;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpResult;
import com.amazonaws.services.cognitoidentityprovider.model.StartUserImportJobRequest;
import com.amazonaws.services.cognitoidentityprovider.model.StartUserImportJobResult;
import com.amazonaws.services.cognitoidentityprovider.model.StopUserImportJobRequest;
import com.amazonaws.services.cognitoidentityprovider.model.StopUserImportJobResult;
import com.amazonaws.services.cognitoidentityprovider.model.TagResourceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.TagResourceResult;
import com.amazonaws.services.cognitoidentityprovider.model.UntagResourceRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UntagResourceResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateAuthEventFeedbackRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateAuthEventFeedbackResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateDeviceStatusResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateGroupRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateGroupResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateIdentityProviderRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateIdentityProviderResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateResourceServerRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateResourceServerResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserAttributesResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolClientRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolClientResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolDomainRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolDomainResult;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolRequest;
import com.amazonaws.services.cognitoidentityprovider.model.UpdateUserPoolResult;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifySoftwareTokenResult;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeRequest;
import com.amazonaws.services.cognitoidentityprovider.model.VerifyUserAttributeResult;

/* loaded from: classes2.dex */
public interface AmazonCognitoIdentityProvider {
    /* renamed from: a */
    AddCustomAttributesResult mo64432a(AddCustomAttributesRequest addCustomAttributesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminConfirmSignUpResult mo64430a(AdminConfirmSignUpRequest adminConfirmSignUpRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminCreateUserResult mo64429a(AdminCreateUserRequest adminCreateUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminDeleteUserAttributesResult mo64428a(AdminDeleteUserAttributesRequest adminDeleteUserAttributesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminDisableProviderForUserResult mo64426a(AdminDisableProviderForUserRequest adminDisableProviderForUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminDisableUserResult mo64425a(AdminDisableUserRequest adminDisableUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminEnableUserResult mo64424a(AdminEnableUserRequest adminEnableUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminGetDeviceResult mo64422a(AdminGetDeviceRequest adminGetDeviceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminGetUserResult mo64421a(AdminGetUserRequest adminGetUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminInitiateAuthResult mo64420a(AdminInitiateAuthRequest adminInitiateAuthRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminLinkProviderForUserResult mo64419a(AdminLinkProviderForUserRequest adminLinkProviderForUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminListDevicesResult mo64418a(AdminListDevicesRequest adminListDevicesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminListGroupsForUserResult mo64417a(AdminListGroupsForUserRequest adminListGroupsForUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminListUserAuthEventsResult mo64416a(AdminListUserAuthEventsRequest adminListUserAuthEventsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminResetUserPasswordResult mo64414a(AdminResetUserPasswordRequest adminResetUserPasswordRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminRespondToAuthChallengeResult mo64413a(AdminRespondToAuthChallengeRequest adminRespondToAuthChallengeRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminSetUserMFAPreferenceResult mo64412a(AdminSetUserMFAPreferenceRequest adminSetUserMFAPreferenceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminSetUserPasswordResult mo64411a(AdminSetUserPasswordRequest adminSetUserPasswordRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminSetUserSettingsResult mo64410a(AdminSetUserSettingsRequest adminSetUserSettingsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminUpdateAuthEventFeedbackResult mo64409a(AdminUpdateAuthEventFeedbackRequest adminUpdateAuthEventFeedbackRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminUpdateDeviceStatusResult mo64408a(AdminUpdateDeviceStatusRequest adminUpdateDeviceStatusRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminUpdateUserAttributesResult mo64407a(AdminUpdateUserAttributesRequest adminUpdateUserAttributesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AdminUserGlobalSignOutResult mo64406a(AdminUserGlobalSignOutRequest adminUserGlobalSignOutRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AssociateSoftwareTokenResult mo64405a(AssociateSoftwareTokenRequest associateSoftwareTokenRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ChangePasswordResult mo64404a(ChangePasswordRequest changePasswordRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ConfirmDeviceResult mo64403a(ConfirmDeviceRequest confirmDeviceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ConfirmForgotPasswordResult mo64402a(ConfirmForgotPasswordRequest confirmForgotPasswordRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ConfirmSignUpResult mo64401a(ConfirmSignUpRequest confirmSignUpRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateGroupResult mo64400a(CreateGroupRequest createGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateIdentityProviderResult mo64399a(CreateIdentityProviderRequest createIdentityProviderRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateResourceServerResult mo64398a(CreateResourceServerRequest createResourceServerRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateUserImportJobResult mo64397a(CreateUserImportJobRequest createUserImportJobRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateUserPoolClientResult mo64396a(CreateUserPoolClientRequest createUserPoolClientRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateUserPoolDomainResult mo64395a(CreateUserPoolDomainRequest createUserPoolDomainRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateUserPoolResult mo64394a(CreateUserPoolRequest createUserPoolRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DeleteUserAttributesResult mo64390a(DeleteUserAttributesRequest deleteUserAttributesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DeleteUserPoolDomainResult mo64388a(DeleteUserPoolDomainRequest deleteUserPoolDomainRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeIdentityProviderResult mo64385a(DescribeIdentityProviderRequest describeIdentityProviderRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeResourceServerResult mo64384a(DescribeResourceServerRequest describeResourceServerRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeRiskConfigurationResult mo64383a(DescribeRiskConfigurationRequest describeRiskConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeUserImportJobResult mo64382a(DescribeUserImportJobRequest describeUserImportJobRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeUserPoolClientResult mo64381a(DescribeUserPoolClientRequest describeUserPoolClientRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeUserPoolDomainResult mo64380a(DescribeUserPoolDomainRequest describeUserPoolDomainRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeUserPoolResult mo64379a(DescribeUserPoolRequest describeUserPoolRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ForgotPasswordResult mo64377a(ForgotPasswordRequest forgotPasswordRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetCSVHeaderResult mo64376a(GetCSVHeaderRequest getCSVHeaderRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetDeviceResult mo64375a(GetDeviceRequest getDeviceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetGroupResult mo64374a(GetGroupRequest getGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetIdentityProviderByIdentifierResult mo64373a(GetIdentityProviderByIdentifierRequest getIdentityProviderByIdentifierRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetSigningCertificateResult mo64372a(GetSigningCertificateRequest getSigningCertificateRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetUICustomizationResult mo64371a(GetUICustomizationRequest getUICustomizationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetUserAttributeVerificationCodeResult mo64370a(GetUserAttributeVerificationCodeRequest getUserAttributeVerificationCodeRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetUserPoolMfaConfigResult mo64369a(GetUserPoolMfaConfigRequest getUserPoolMfaConfigRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetUserResult mo64368a(GetUserRequest getUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GlobalSignOutResult mo64367a(GlobalSignOutRequest globalSignOutRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    InitiateAuthResult mo64366a(InitiateAuthRequest initiateAuthRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListDevicesResult mo64365a(ListDevicesRequest listDevicesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListGroupsResult mo64364a(ListGroupsRequest listGroupsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListIdentityProvidersResult mo64363a(ListIdentityProvidersRequest listIdentityProvidersRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListResourceServersResult mo64362a(ListResourceServersRequest listResourceServersRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListTagsForResourceResult mo64361a(ListTagsForResourceRequest listTagsForResourceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListUserImportJobsResult mo64360a(ListUserImportJobsRequest listUserImportJobsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListUserPoolClientsResult mo64359a(ListUserPoolClientsRequest listUserPoolClientsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListUserPoolsResult mo64358a(ListUserPoolsRequest listUserPoolsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListUsersInGroupResult mo64357a(ListUsersInGroupRequest listUsersInGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListUsersResult mo64356a(ListUsersRequest listUsersRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ResendConfirmationCodeResult mo64355a(ResendConfirmationCodeRequest resendConfirmationCodeRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    RespondToAuthChallengeResult mo64354a(RespondToAuthChallengeRequest respondToAuthChallengeRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetRiskConfigurationResult mo64353a(SetRiskConfigurationRequest setRiskConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetUICustomizationResult mo64352a(SetUICustomizationRequest setUICustomizationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetUserMFAPreferenceResult mo64351a(SetUserMFAPreferenceRequest setUserMFAPreferenceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetUserPoolMfaConfigResult mo64350a(SetUserPoolMfaConfigRequest setUserPoolMfaConfigRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetUserSettingsResult mo64349a(SetUserSettingsRequest setUserSettingsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SignUpResult mo64348a(SignUpRequest signUpRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    StartUserImportJobResult mo64347a(StartUserImportJobRequest startUserImportJobRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    StopUserImportJobResult mo64346a(StopUserImportJobRequest stopUserImportJobRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    TagResourceResult mo64345a(TagResourceRequest tagResourceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UntagResourceResult mo64344a(UntagResourceRequest untagResourceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateAuthEventFeedbackResult mo64343a(UpdateAuthEventFeedbackRequest updateAuthEventFeedbackRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateDeviceStatusResult mo64342a(UpdateDeviceStatusRequest updateDeviceStatusRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateGroupResult mo64341a(UpdateGroupRequest updateGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateIdentityProviderResult mo64340a(UpdateIdentityProviderRequest updateIdentityProviderRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateResourceServerResult mo64339a(UpdateResourceServerRequest updateResourceServerRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateUserAttributesResult mo64338a(UpdateUserAttributesRequest updateUserAttributesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateUserPoolClientResult mo64337a(UpdateUserPoolClientRequest updateUserPoolClientRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateUserPoolDomainResult mo64336a(UpdateUserPoolDomainRequest updateUserPoolDomainRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateUserPoolResult mo64335a(UpdateUserPoolRequest updateUserPoolRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VerifySoftwareTokenResult mo64334a(VerifySoftwareTokenRequest verifySoftwareTokenRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VerifyUserAttributeResult mo64333a(VerifyUserAttributeRequest verifyUserAttributeRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void m64436a(Region region) throws IllegalArgumentException;

    /* renamed from: a */
    void mo64431a(AdminAddUserToGroupRequest adminAddUserToGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64427a(AdminDeleteUserRequest adminDeleteUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64423a(AdminForgetDeviceRequest adminForgetDeviceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64415a(AdminRemoveUserFromGroupRequest adminRemoveUserFromGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64393a(DeleteGroupRequest deleteGroupRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64392a(DeleteIdentityProviderRequest deleteIdentityProviderRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64391a(DeleteResourceServerRequest deleteResourceServerRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64389a(DeleteUserPoolClientRequest deleteUserPoolClientRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64387a(DeleteUserPoolRequest deleteUserPoolRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64386a(DeleteUserRequest deleteUserRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo64378a(ForgetDeviceRequest forgetDeviceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void m64435a(String str) throws IllegalArgumentException;

    /* renamed from: b_ */
    ResponseMetadata mo64331b_(AmazonWebServiceRequest amazonWebServiceRequest);

    /* renamed from: e */
    void m64434e();
}
