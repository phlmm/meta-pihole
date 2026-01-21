require recipes-core/images/core-image-minimal.bb

DESCRIPTION = "Pi-Hole"

IMAGE_INSTALL:append = " \
        bash \
        bind-utils \
        binutils \
        can-tools \
        coreutils \
        curl \
        gawk \
        glibc-utils \
        i2c-tools \
        iproute2-ss \
        kernel-image \
        kernel-modules \
        mbedtls \
        ncurses \
        nettle \
        openssh \
        openssh-sftp \
        openssl \
        pi-hole \
        python3 \
        rsync \
        sed \
        sudo \
        unbound \
        vim \
        wireguard-tools \
        netcat \
"

# Remove the kernel from the /boot partition because it is in rootfs
RPI_EXTRA_IMAGE_BOOT_FILES:remove = "${KERNEL_IMAGETYPE}"

inherit extrausers
PASSWD = "Hpyznk7TJID"
EXTRA_USERS_PARAMS = "\
    useradd  -d /home/admin --groups sudo --shell /bin/bash --password ${PASSWD} admin; \
"

# add a new CONVERSION operation to copy the .wic.bz2 file to a .img file to be friendly to
# Raspberry Pi Imager which expects a .img
# CONVERSION operation is automatically appended to do_image_wic()
CONVERSIONTYPES:append = " img"
IMAGE_FSTYPES:append = " wic.bz2.img"
# use dd and its conv=sync option to pad the img file to a multiple of sector size to keep Imager happy
CONVERSION_CMD:img = "dd if=${IMAGE_NAME}.wic.bz2 of=${IMAGE_NAME}.img conv=sync"
