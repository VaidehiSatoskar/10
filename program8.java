class Pattern{
        public static void main(String[] args){
                int R=4;
                for(int i=1;i<=R;i++){
			int num=i;
                        for(int j=i;j<=R;j++){
                                System.out.print(num + "        ");
                                num++;
                        }
                        System.out.println();
                }
        }
}
