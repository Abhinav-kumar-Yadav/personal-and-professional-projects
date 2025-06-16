import smtplib
from email.message import EmailMessage

# Your Gmail credentials
EMAIL_ADDRESS = 'pratiksing0069@gmail.com'
EMAIL_PASSWORD = 'soyocstdwhacvgvv'  # <-- paste your 16-char App Password here (no spaces)

# Compose the email
msg = EmailMessage()
msg['Subject'] = 'Test Email via Gmail SMTP'
msg['From'] = EMAIL_ADDRESS
msg['To'] = 'pratiksing0069@gmail.com'
msg.set_content('This is a test email sent via Gmail SMTP using Python.')

# Connect and send the email
with smtplib.SMTP_SSL('smtp.gmail.com', 465) as smtp:
    smtp.login(EMAIL_ADDRESS, EMAIL_PASSWORD)
    smtp.send_message(msg)

print("✅ Email sent successfully!")
